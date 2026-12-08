/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.budgetbuddy;

public class Transaction {

    //DECLARE VARIABLES
    private String description;
    private double amount;
    private String category;

    //CREATE CONSTRUCTOR
    //Stores the information entered by the user
    public Transaction(String description, double amount, String category) {
        this.description = description;
        this.amount = amount;
        this.category = category;
    }

    //GET DESCRIPTION
    public String getDescription() {
        return description;
    }

    //GET AMOUNT
    public double getAmount() {
        return amount;
    }

    //GET CATEGORY
    public String getCategory() {
        return category;
    }

    //DISPLAY TRANSACTION
    public String displayTransaction() {
        return description + " - $" + String.format("%.2f", amount);
    }
}
