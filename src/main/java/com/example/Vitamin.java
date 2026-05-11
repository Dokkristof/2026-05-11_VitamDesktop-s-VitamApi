package com.example;

public class Vitamin {
    private int id;
    private String name;
    private String form;
    private Double price;


    public Vitamin() {
    }

    public Vitamin(String form, String name, Double price) {
        this.form = form;
        this.name = name;
        this.price = price;
    }

    public Vitamin(String form, int id, String name, Double price) {
        this.form = form;
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setForm(String form) {
        this.form = form;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getForm() {
        return form;
    }

    public Double getPrice() {
        return price;
    }
}
