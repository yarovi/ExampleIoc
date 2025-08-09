package com.bootcamp.example_app1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExampleApp1Application {

	public static void main(String[] args) {
		SpringApplication.run(ExampleApp1Application.class, args);
		System.out.println("Hola, BootCamp de Spring boot");

		Vehicle vehicle = new Vehicle("0666EVL", "Carro 4x4");
		Traveller tourist = new Traveller("Dr. Juancito",vehicle);
		System.out.println("Desplazandoce! Costo: " + tourist.move(15) + "S/.");
		System.out.println("Desplazandoce! Costo: " + tourist.move(1) + "S/.");
		System.out.println("Desplazandoce! Costo: " + tourist.move(42) + "S/.");
	}

}
