package com.example.demo.service;

import com.example.demo.model.*;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public Order placeOrder(String customerName, String customerPhone, String customerAddress,
                            List<CartItem> cartItems) {
        // Tính tổng tiền
        long totalAmount = cartItems.stream().mapToLong(CartItem::getTotalPrice).sum();

        // Tạo Order
        Order order = new Order();
        order.setCustomerName(customerName);
        order.setCustomerPhone(customerPhone);
        order.setCustomerAddress(customerAddress);
        order.setTotalAmount(totalAmount);

        // Tạo các OrderDetail
        List<OrderDetail> details = new ArrayList<>();
        for (CartItem cartItem : cartItems) {
            Product product = productRepository.findById(cartItem.getProductId()).orElse(null);
            OrderDetail detail = new OrderDetail();
            detail.setOrder(order);
            detail.setProduct(product);
            detail.setQuantity(cartItem.getQuantity());
            detail.setPrice(cartItem.getPrice());
            details.add(detail);
        }
        order.setOrderDetails(details);

        // Lưu vào DB (cascade sẽ lưu OrderDetail)
        return orderRepository.save(order);
    }
}
