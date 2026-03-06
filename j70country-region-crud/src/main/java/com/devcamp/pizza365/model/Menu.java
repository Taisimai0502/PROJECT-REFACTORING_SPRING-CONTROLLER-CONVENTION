package com.devcamp.pizza365.model;

import javax.persistence.*;

@Entity
@Table(name = "menus")
public class Menu {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String size; // S, M, L
    private int diameter; // Đường kính
    private int grilledBeef; // Số lượng bò nướng
    private int salad; // Số lượng salad
    private int drinkAmount; // Số lượng đồ uống
    private long price;
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }
    public String getSize() {
        return size;
    }
    public void setSize(String size) {
        this.size = size;
    }
    public int getDiameter() {
        return diameter;
    }
    public void setDiameter(int diameter) {
        this.diameter = diameter;
    }
    public int getGrilledBeef() {
        return grilledBeef;
    }
    public void setGrilledBeef(int grilledBeef) {
        this.grilledBeef = grilledBeef;
    }
    public int getSalad() {
        return salad;
    }
    public void setSalad(int salad) {
        this.salad = salad;
    }
    public int getDrinkAmount() {
        return drinkAmount;
    }
    public void setDrinkAmount(int drinkAmount) {
        this.drinkAmount = drinkAmount;
    }
    public long getPrice() {
        return price;
    }
    public void setPrice(long price) {
        this.price = price;
    }
    public Menu(long id, String size, int diameter, int grilledBeef, int salad, int drinkAmount, long price) {
        this.id = id;
        this.size = size;
        this.diameter = diameter;
        this.grilledBeef = grilledBeef;
        this.salad = salad;
        this.drinkAmount = drinkAmount;
        this.price = price;
    }
    public Menu() {
    }

}