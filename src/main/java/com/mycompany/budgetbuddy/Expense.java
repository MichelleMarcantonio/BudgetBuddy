/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.mycompany.budgetbuddy;

//EXTENDS TRANSACTION
//Expense is a child of the Transaction class
public class Expense extends Transaction {

    //CREATE CONSTRUCTOR
    public Expense(String description, double amount, String category) {

        //Super calls the constructor from the parent class
        super(description, amount, category);
    }

    //OVERRIDE METHOD
    //Changes how the transaction is displayed
    @Override
    public String displayTransaction() {
        return getDescription() + " - " + getCategory()
                + " - $" + String.format("%.2f", getAmount());
    }
}
