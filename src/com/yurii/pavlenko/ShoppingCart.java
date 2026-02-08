package com.yurii.pavlenko;

/**
 * ShoppingCart: Calculates the total cost of items in a shopping bag.
 * Demonstrates inline initialization and the summation of array elements.
 */
public class ShoppingCart {
    public static void main(String[] args) {
        // Fast initialization of item prices
        int[] itemPrices = {5, 7, 2, 9};

        // Summing up the elements.
        // We initialize a variable 'total' to store the cumulative sum
        int total = itemPrices[0] + itemPrices[1] + itemPrices[2] + itemPrices[3];

        // Display the final check to the buyer
        System.out.println("Total amount to pay: " + total + " credits");
    }
}