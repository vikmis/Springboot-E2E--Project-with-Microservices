package com.microservices.orderservice.external.decoder;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.microservices.orderservice.exception.OrderServiceException;
import com.microservices.orderservice.model_dto.ErrorResponse;
import feign.Response;
import feign.codec.ErrorDecoder;
import lombok.extern.slf4j.Slf4j;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

@Slf4j
public class CustomErrorDecoder implements ErrorDecoder {

    private final ObjectMapper mapper = new ObjectMapper();

    @Override
    public Exception decode(String methodKey, Response response) {
        String url = response.request().url();
        int status = response.status();
        String service =
            response.request() != null
                && response.request().requestTemplate() != null
                && response.request().requestTemplate().feignTarget() != null
                ? response.request().requestTemplate().feignTarget().name()
                : "unknown-service";

        String body = "";
        try {
            if (response.body() != null) {
                try (InputStream is = response.body().asInputStream()) {
                    body = new String(is.readAllBytes(), StandardCharsets.UTF_8);
                }
            }

            // Try strict ErrorResponse first
            ErrorResponse er = null;
            try {
                if (!body.isBlank()) {
                    er = mapper.readValue(body, ErrorResponse.class);
                }
            } catch (Exception ignore) { /* fall back to generic parsing */ }

            String message = null;
            String code = null;

            if (er != null) {
                message = er.getMessage();
                code = er.getErrorCode();
            } else if (!body.isBlank()) {
                // Generic JSON fallback
                JsonNode n = mapper.readTree(body);
                message = pick(n, "message", "error", "details", "title", "reason");
                code = pick(n, "errorCode", "code", "status");
            }

            if (message == null || message.isBlank()) message = "Remote error";
            if (code == null || code.isBlank()) code = "REMOTE_ERROR";

            String enriched = String.format(
                "%s | status=%d | svc=%s | url=%s", message, status, service, url);

            log.error("Feign error: {} | body={}", enriched, truncate(body, 2000));
            return new OrderServiceException(enriched, code);

        } catch (Exception ex) {
            String fallback = String.format(
                "Remote error %d | svc=%s | url=%s", status, service, url);
            log.error("Error decoding feign response: {} | body={}", ex.getMessage(), truncate(body, 2000));
            return new OrderServiceException(fallback, "DECODING_FAILURE");
        }
    }

    private String pick(JsonNode n, String... keys) {
        if (n == null) return null;
        for (String k : keys) {
            JsonNode v = n.get(k);
            if (v != null && !v.isNull()) return v.asText();
        }
        return null;
    }

    private String truncate(String s, int max) {
        if (s == null) return null;
        return s.length() <= max ? s : s.substring(0, max) + "...";
    }
}
