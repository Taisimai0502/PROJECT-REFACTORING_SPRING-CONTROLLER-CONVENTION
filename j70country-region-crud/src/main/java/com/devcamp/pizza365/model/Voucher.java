package com.devcamp.pizza365.model;

import javax.persistence.*;

@Entity
@Table(name = "vouchers")
public class Voucher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(unique = true, nullable = false)
    private String voucherCode;

    private int discount; // Phần trăm giảm giá

    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getVoucherCode() { return voucherCode; }
    public void setVoucherCode(String voucherCode) { this.voucherCode = voucherCode; }
    public int getDiscount() { return discount; }
    public void setDiscount(int discount) { this.discount = discount; }
}