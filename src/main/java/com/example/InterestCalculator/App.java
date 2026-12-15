package com.example.InterestCalculator;



public class App {

    public static double calculateSimpleInterest(double principal, double rate, double time) {
        if (principal < 0 || rate < 0 || time < 0) {
            throw new IllegalArgumentException("Principal, rate, and time must be non-negative.");
        }
        return (principal * rate * time) / 100.0;
    }

    public static double calculateTotalAmount(double principal, double rate, double time) {
        return principal + calculateSimpleInterest(principal, rate, time);
    }

    public static void main(String[] args) {
        double principal = 10000.0;
        double rate = 5.0;
        double time = 2.0;

        double interest = calculateSimpleInterest(principal, rate, time);
        double total = calculateTotalAmount(principal, rate, time);

        System.out.println("=== Interest Calculator ===");
        System.out.println("Principal: " + principal);
        System.out.println("Rate: " + rate + "%");
        System.out.println("Time: " + time + " years");
        System.out.println("Simple Interest: " + interest);
        System.out.println("Total Amount: " + total);
    }
}
