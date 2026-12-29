package com.capgemini.training.methods.level1;

import java.util.Scanner;

/**
 * Calculates the wind chill temperature given temperature and wind speed.
 *
 * @author Anand
 * @since 29-12-2026
 */
public class WindChillCalculator {
    public double calculateWindChill(double temperature, double windSpeed) {
        return 35.74 + 0.6215 * temperature
                + (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        WindChillCalculator calculator = new WindChillCalculator();

        System.out.print("Enter temperature (Fahrenheit): ");
        double temperature = input.nextDouble();
        System.out.print("Enter wind speed (mph): ");
        double windSpeed = input.nextDouble();

        double windChill = calculator.calculateWindChill(temperature, windSpeed);
        System.out.println("Wind Chill Temperature: " + windChill);

        input.close();
    }
}
