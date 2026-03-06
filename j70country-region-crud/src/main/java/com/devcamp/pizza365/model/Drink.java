package com.devcamp.pizza365.model;

import javax.persistence.*;

@Entity
@Table(name = "drinks")
public class Drink {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String drinkCode;
    private String drinkName;
    private long price;

    // Getters and Setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }
    public String getDrinkCode() { return drinkCode; }
    public void setDrinkCode(String drinkCode) { this.drinkCode = drinkCode; }
    public String getDrinkName() { return drinkName; }
    public void setDrinkName(String drinkName) { this.drinkName = drinkName; }
    public long getPrice() { return price; }
    public void setPrice(long price) { this.price = price; }
}