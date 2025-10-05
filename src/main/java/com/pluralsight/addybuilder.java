package com.pluralsight;

public class addybuilder  {
    public static void main(String[] args) {
       StringBuilder addy = new StringBuilder();
        String fullName = "Grover Smith";
        String billingAddress = "123 Main Street\nMiddleton, TX 75111";
        String shippingAddress = "456 Big Sky Blvd\nOuter Rim, TX 75333";


        addy.append("Customer Name: ").append(fullName).append("\n\n");
        addy.append("Billing Address:\n").append(billingAddress).append("\n\n");
        addy.append("Shipping Address:\n").append(shippingAddress);

        // Output the result
        System.out.println(addy);

    }
}
