package salarycalculator;

import java.util.Scanner;

public class SalaryCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        final int NUMBER_OF_EMPLOYEES = 4;

        //Creates loop by creating variable i and checking comparing the loop number to the number of employees, closing out the loop if the loop# is greater than the number of employees.
        for (int i = 1; i <= NUMBER_OF_EMPLOYEES; i++) {
            System.out.println("Employee #" + i + ":");

            System.out.print(" Enter employee name: ");
            String name = scanner.nextLine().trim();
            //Gets hours worked
            double hours = getValidDouble(scanner, " Enter hours worked this week: ", 0, 100);
            //Gets hourly pay rate
            double rate = getValidDouble(scanner, " Enter hourly pay rate ($): ", 0, 500);

            double pay = calculatePay(hours, rate);

            System.out.printf("\n %-20s %-12s %10s%n", "Name", "Hours", "Gross Pay");
            System.out.printf(" %-20s %12.2f $%9.2f%n%n", name, hours, pay);

 
        }

        scanner.close();
    }

    public static double calculatePay(double hours, double rate) {
        final double STANDARD_HOURS = 40.0;
        final double OVERTIME_RATE = 1.5;

        if (hours <= STANDARD_HOURS) {
            return hours * rate;
        } else {
            return (STANDARD_HOURS * rate) + ((hours - STANDARD_HOURS) * rate * OVERTIME_RATE);
        }
    }

    public static double getValidDouble(Scanner scanner, String prompt, double min, double max) {
        double value = 0; // Defines default value
        boolean valid = false;

        do {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                value = scanner.nextDouble();
                scanner.nextLine(); // 

                if (value >= min && value <= max) {
                    valid = true;
                } else {
                    System.out.printf("Error: Please enter a number between %.1f and %.1f%n", min, max);
                }
            } else {
                System.out.println("Error: Please enter a valid number");
                scanner.nextLine(); 
            }
        } while (!valid);

        return value;
    }
}