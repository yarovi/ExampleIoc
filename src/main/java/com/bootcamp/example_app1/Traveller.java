package com.bootcamp.example_app1;

public class Traveller {
    private String name;
    private Vehicle vehicle = new Vehicle("AU100", "Carro 4x4");

    public Traveller(String name) {
        this.name = name;
    }

    public Double move(Integer km) {
        System.out.println("viajando " + km);
        Double cost = vehicle.move(km);
        return cost;
    }
}
