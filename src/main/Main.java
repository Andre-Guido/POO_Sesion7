package main;

import models.Persona;

import java.time.LocalDate;
import java.time.Period;

public class Main {
    public static void main(String[] args) {
        LocalDate hoy = LocalDate.now();
        Persona sara = new Persona ("Ruiz", "Sara", new LocalDate( 2007, 8, 27), false);
        System.out.println(sara);

        int edad = Period.between(sara.getFechaNacimiento(), hoy) .getYears();
        System.out.println(sara.getNombres() + " tiene " + edad + " años.");
    }

}
