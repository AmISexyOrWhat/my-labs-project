package com.vladislav.labs.model;

public class Planet {
    private Integer id;
    private String name;
    private Integer diameter;

    public Planet(Integer id, String name, Integer diameter) {
        this.id = id;
        this.name = name;
        this.diameter = diameter;
    }
    public Planet() {
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public Integer getDiameter() { return diameter; }

    public void setId(Integer id) {
        this.id = id;
    }
    @Override
    public String toString() {
        return "Planet{id=" + id + ", name='" + name + "', diameter=" + diameter + "}";
    }
}
