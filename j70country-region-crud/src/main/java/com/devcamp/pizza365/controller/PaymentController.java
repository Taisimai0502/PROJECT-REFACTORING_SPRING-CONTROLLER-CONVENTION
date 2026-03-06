package com.devcamp.pizza365.controller;

import com.devcamp.pizza365.model.Order;
import com.devcamp.pizza365.model.Payment;
import com.devcamp.pizza365.repository.OrderRepository;
import com.devcamp.pizza365.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    // 1. Lấy danh sách - Trả về ResponseEntity phù hợp Convention
    @GetMapping("/payments")
    public ResponseEntity<List<Payment>> getAllPayments() {
        try {
            return new ResponseEntity<>(paymentRepository.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 3. Tạo mới Payment - URL phân cấp theo chuẩn RESTful
    @PostMapping("/orders/{orderId}/payment")
    public ResponseEntity<Object> createPayment(@PathVariable Long orderId, @RequestBody Payment paymentData) {
        try {
            Optional<Order> orderData = orderRepository.findById(orderId);
            if (orderData.isPresent()) {
                Order order = orderData.get();
                if (order.getPayment() != null) {
                    return new ResponseEntity<>("Order này đã có Payment!", HttpStatus.BAD_REQUEST);
                }
                paymentData.setOrder(order);
                Payment savedPayment = paymentRepository.save(paymentData);
                return new ResponseEntity<>(savedPayment, HttpStatus.CREATED);
            }
            return new ResponseEntity<>("Không tìm thấy Order", HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}