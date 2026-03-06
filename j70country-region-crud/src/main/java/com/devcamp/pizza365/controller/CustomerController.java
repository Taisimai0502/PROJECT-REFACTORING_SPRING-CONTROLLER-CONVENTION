package com.devcamp.pizza365.controller;

import com.devcamp.pizza365.model.Customer;
import com.devcamp.pizza365.model.Order;
import com.devcamp.pizza365.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashSet;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class CustomerController {

    @Autowired
    private CustomerRepository customerRepository;

    // 1. Lấy tất cả khách hàng - Trả về 200 OK
    @GetMapping("/customers")
    public ResponseEntity<List<Customer>> getAllCustomers() {
        try {
            List<Customer> customers = customerRepository.findAll();
            return new ResponseEntity<>(customers, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // 2. Tạo mẫu dữ liệu test - Trả về 201 Created
    @PostMapping("/customers/test")
    public ResponseEntity<Customer> createSampleData() {
        try {
            Customer newCustomer = new Customer();
            // Thêm timestamp để tránh lỗi trùng username unique khi test nhiều lần
            newCustomer.setUsername("devcamp_user_" + System.currentTimeMillis()); 
            newCustomer.setFirstname("Nguyen");
            newCustomer.setLastname("Van A");

            Order order1 = new Order();
            order1.setCreatedAt(new Date());
            order1.setCustomer(newCustomer);

            Order order2 = new Order();
            order2.setCreatedAt(new Date());
            order2.setCustomer(newCustomer);

            HashSet<Order> orders = new HashSet<>();
            orders.add(order1);
            orders.add(order2);

            newCustomer.setOrders(orders);

            Customer savedCustomer = customerRepository.save(newCustomer);
            return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
        @PostMapping("/customers")
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer pCustomer) {
        try {
            Customer savedCustomer = customerRepository.save(pCustomer);
            return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}