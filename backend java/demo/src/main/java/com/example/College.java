package com.example;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class College {
    @Id
    private int id;
    private String name;

    // Constructors
    public College() {
    }

    public College(String name) {
        this.name = name;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
