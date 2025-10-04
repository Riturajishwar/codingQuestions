package com.example.demo;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

class Product {
    String name;
    double price;
    int stock;
    LocalDateTime expiry;

    public Product(String name, double price, int stock, LocalDateTime expiry) {
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.expiry = expiry;
    }

    public String getName() {
        return name;
    }


    public double getPrice() {
        return price;
    }


    public int getStock() {
        return stock;
    }

    public LocalDateTime getExpiry() {
        return expiry;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                ", expiry=" + expiry +
                '}';
    }

    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product("Laptop", 50000, 10, LocalDateTime.now().plusMonths(2)),
                new Product("Desktop", 50000, 5, LocalDateTime.now().plusMonths(3)),
                new Product("Mouse", 500, 50, LocalDateTime.now().plusMonths(1)),
                new Product("Keyboard", 500, 40, LocalDateTime.now().plusMonths(1)),
                new Product("Monitor", 8000, 15, LocalDateTime.now().plusMonths(2)),
                new Product("Printer", 8000, 8, LocalDateTime.now().plusMonths(1)),
                new Product("Speaker", 3000, 20, LocalDateTime.now().plusMonths(2))
        );

        //Filter out products whose stock is less than 30 and sort them by expiry date.

        products.stream().filter(i-> i.getStock() < 30)
                .sorted(Comparator.comparing(Product::getExpiry))
                .forEach(i-> System.out.println(i.getName() + "," + i.getStock() + ": " + i.getExpiry()));
    }
}