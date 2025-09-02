package com.microservices.orderservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.microservices.orderservice.entity.Order;
import com.microservices.orderservice.exception.OrderServiceException;
import com.microservices.orderservice.external.client.PaymentServiceClient;
import com.microservices.orderservice.external.client.ProductServiceClient;
import com.microservices.orderservice.external.payment.PaymentMode;
import com.microservices.orderservice.external.payment.PaymentRequest;
import com.microservices.orderservice.external.response.ProductResponse;
import com.microservices.orderservice.model_dto.OrderRequest;
import com.microservices.orderservice.model_dto.OrderResponse;
import com.microservices.orderservice.repo.OrderRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private ProductServiceClient productServiceClient;
    
    @Autowired
    private PaymentServiceClient paymentServiceClient;

    @Override
    @Transactional
    public OrderResponse placeOrder(OrderRequest orderRequest) {
        	
        	 try {
                 log.info("Placing Order Request: {}", orderRequest);

                 // Step 1: Reduce product quantity
                 productServiceClient.reduceQuantity(orderRequest.getProductId(), orderRequest.getQuantity());

                 // Step 2: Fetch product info (to calculate total price)
                 ProductResponse product = productServiceClient.getProduct(orderRequest.getProductId());
                 double totalPrice = orderRequest.getQuantity() * 100.0; // or product.getPrice()

                 // Step 3: Save order with status = "CREATED"
                 Order order = Order.builder()
                         .productId(orderRequest.getProductId())
                         .quantity(orderRequest.getQuantity())
                         .totalPrice(totalPrice)
                         .status("CREATED")
                         .build();
                 order = orderRepository.save(order);

                 log.info("Order persisted with ID: {} and status CREATED", order.getOrderId());

                 // Step 4: Call payment-service to perform payment
                 PaymentRequest paymentRequest = PaymentRequest.builder()
                         .orderId(String.valueOf(order.getOrderId()))
                         .amount(order.getTotalPrice())
                         .paymentMode(PaymentMode.UPI) // TODO: take from orderRequest if available
                         .referenceNumber("TXN-" + order.getOrderId())
                         .build();

                 Long paymentId = paymentServiceClient.doPayment(paymentRequest);
				
                 log.info("Payment successful with ID: {}", paymentId);

                 // Step 5: Update order status to "PLACED"
                 order.setStatus("PLACED");
                 Order updatedOrder = orderRepository.save(order);

                 return mapToResponse(updatedOrder);

             } catch (Exception e) {
                 throw new OrderServiceException("Failed to place order", "ORDER_CREATE_FAILED", e);
             }
    }
    @Override
    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponse getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new OrderServiceException("Order not found", "ORDER_NOT_FOUND"));
        return mapToResponse(order);
    }

    @Override
    public void deleteOrderById(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new OrderServiceException("Order not found", "ORDER_NOT_FOUND");
        }
        orderRepository.deleteById(id);
    }

    private OrderResponse mapToResponse(Order order) {
        return OrderResponse.builder()
                .orderId(order.getOrderId())
                .productId(order.getProductId())
                .quantity(order.getQuantity())
                .totalPrice(order.getTotalPrice())
                .status(order.getStatus())
                .build();
    }
}
