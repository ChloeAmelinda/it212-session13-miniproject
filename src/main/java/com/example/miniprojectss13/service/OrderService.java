package com.example.miniprojectss13.service;

import com.example.miniprojectss13.dto.CheckoutItemRequest;
import com.example.miniprojectss13.dto.CheckoutRequest;
import com.example.miniprojectss13.dto.OrderResponse;
import com.example.miniprojectss13.entity.Order;
import com.example.miniprojectss13.entity.OrderItem;
import com.example.miniprojectss13.entity.Product;
import com.example.miniprojectss13.entity.User;
import com.example.miniprojectss13.exception.BadRequestException;
import com.example.miniprojectss13.exception.ResourceNotFoundException;
import com.example.miniprojectss13.mapper.OrderMapper;
import com.example.miniprojectss13.repository.OrderRepository;
import com.example.miniprojectss13.repository.ProductRepository;
import com.example.miniprojectss13.repository.UserRepository;
import com.example.miniprojectss13.security.UserPrincipal;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final OrderMapper orderMapper;

    @Transactional
    public OrderResponse checkout(CheckoutRequest request) {
        User user = getCurrentUser();
        Order order = Order.builder()
                .user(user)
                .totalAmount(BigDecimal.ZERO)
                .orderStatus("CREATED")
                .paymentStatus("PAID")
                .build();

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CheckoutItemRequest itemRequest : request.getItems()) {
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm ID: " + itemRequest.getProductId()));

            if (!"ACTIVE".equalsIgnoreCase(product.getStatus())) {
                throw new BadRequestException("Sản phẩm không còn hoạt động: " + product.getProductName());
            }

            if (product.getStockQuantity() < itemRequest.getQuantity()) {
                throw new BadRequestException("Sản phẩm không đủ tồn kho: " + product.getProductName());
            }

            BigDecimal lineTotal = product.getPrice().multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            OrderItem orderItem = OrderItem.builder()
                    .product(product)
                    .quantity(itemRequest.getQuantity())
                    .unitPrice(product.getPrice())
                    .lineTotal(lineTotal)
                    .build();

            product.setStockQuantity(product.getStockQuantity() - itemRequest.getQuantity());
            order.addItem(orderItem);
            totalAmount = totalAmount.add(lineTotal);
        }

        order.setTotalAmount(totalAmount);
        Order savedOrder = orderRepository.save(order);

        Order orderWithItems = orderRepository.findByIdWithItems(savedOrder.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đơn hàng ID: " + savedOrder.getId()));
        return orderMapper.toResponse(orderWithItems);
    }

    @Transactional(readOnly = true)
    public OrderResponse getOrder(Long orderId) {
        User user = getCurrentUser();
        Order order = orderRepository.findByIdAndUserIdWithItems(orderId, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy đơn hàng ID: " + orderId));
        return orderMapper.toResponse(order);
    }

    private User getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !(authentication.getPrincipal() instanceof UserPrincipal principal)) {
            throw new BadRequestException("Không xác định được người dùng hiện tại");
        }

        return userRepository.findById(principal.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy user ID: " + principal.getId()));
    }
}
