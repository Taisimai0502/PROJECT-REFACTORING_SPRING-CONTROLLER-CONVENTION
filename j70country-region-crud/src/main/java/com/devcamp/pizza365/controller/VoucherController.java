package com.devcamp.pizza365.controller;

import com.devcamp.pizza365.model.Voucher;
import com.devcamp.pizza365.repository.VoucherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/api")
public class VoucherController {
    @Autowired
    private VoucherRepository voucherRepository;

    @GetMapping("/vouchers")
    public ResponseEntity<List<Voucher>> getAllVouchers() {
        return new ResponseEntity<>(voucherRepository.findAll(), HttpStatus.OK);
    }

    @PostMapping("/vouchers")
    public ResponseEntity<Voucher> createVoucher(@RequestBody Voucher pVoucher) {
        return new ResponseEntity<>(voucherRepository.save(pVoucher), HttpStatus.CREATED);
    }
    
    @DeleteMapping("/vouchers/{id}")
    public ResponseEntity<HttpStatus> deleteVoucher(@PathVariable Long id) {
        voucherRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}