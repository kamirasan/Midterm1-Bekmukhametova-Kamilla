package com.example.midterm.service;

import com.example.midterm.entity.Order;
import com.example.midterm.entity.User;
import com.example.midterm.exception.NotFoundException;
import com.example.midterm.repository.OrderRepository;
import com.example.midterm.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }


    public List<Order> getAll() {
        return orderRepository.findAll();
    }


    public List<Order> getByUserId(Long userId) {
        return orderRepository.findByUserId(userId);
    }


    public Order getById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Order not found with id: " + id));
    }


    public Order create(Long userId, Order order) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + userId));
        order.setUser(user);
        return orderRepository.save(order);
    }


    public Order update(Long id, Order updatedOrder) {
        Order order = getById(id);
        order.setProductName(updatedOrder.getProductName());
        order.setPrice(updatedOrder.getPrice());
        order.setQuantity(updatedOrder.getQuantity());
        return orderRepository.save(order);
    }


    public void delete(Long id) {
        getById(id);
        orderRepository.deleteById(id);
    }
}
