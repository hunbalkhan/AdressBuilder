package com.pluralsight;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StringBuilder stringBuilder = new StringBuilder();
        Scanner scanner = new Scanner(System.in);


        // Alooooot of prompting to gain information.
        System.out.print("---------------------Address Builder---------------------\n");
        System.out.print("Please provide the following information:\n");

        System.out.print("Full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Billing Street: ");
        String billingStreet = scanner.nextLine();

        System.out.print("Billing City: ");
        String billingCity = scanner.nextLine();

        System.out.print("Billing State: ");
        String billingState = scanner.nextLine();

        System.out.print("Billing Zip: ");
        String billingZip = scanner.nextLine();

        System.out.print("Shipping Street: ");
        String shippingStreet = scanner.nextLine();

        System.out.print("Shipping City: ");
        String shippingCity = scanner.nextLine();

        System.out.print("Shipping State: ");
        String shippingState = scanner.nextLine();

        System.out.print("Shipping Zip: ");
        String shippingZip = scanner.nextLine();

        // Going to now build the whole address
        stringBuilder.append(fullName).append("\n");
        stringBuilder.append("Billing Address: \n");
        stringBuilder.append(billingStreet).append("\n");
        stringBuilder.append(billingCity).append(",").append(billingState).append(" ").append(billingZip).append("\n\n");

        stringBuilder.append("Shipping Address:\n");
        stringBuilder.append(shippingStreet).append("\n");
        stringBuilder.append(shippingCity).append(",").append(shippingState).append(" ").append(shippingZip);

        // Finally printing final results:
        System.out.println("----------Customer Information----------");
        System.out.println(stringBuilder.toString());


    }
}