/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.mycompany.budgetbuddy;

public class Budget {

    //DECLARE VARIABLES
    private double monthlyBudget;
    private double totalExpenses;

    //CREATE CONSTRUCTOR
    public Budget() {
        monthlyBudget = 0;
        totalExpenses = 0;
    }

    //SET MONTHLY BUDGET
    public void setBudget(double monthlyBudget) {
        this.monthlyBudget = monthlyBudget;
    }

    //GET MONTHLY BUDGET
    public double getBudget() {
        return monthlyBudget;
    }

    //ADD EXPENSE
    public void addExpense(double amount) {
        totalExpenses = totalExpenses + amount;
    }

    //REMOVE EXPENSE
    public void removeExpense(double amount) {
        totalExpenses = totalExpenses - amount;
    }

    //GET TOTAL EXPENSES
    public double getTotalExpenses() {
        return totalExpenses;
    }

    //CALCULATE REMAINING BUDGET
    public double getRemainingBudget() {
        return monthlyBudget - totalExpenses;
    }

    //CHECK IF USER IS OVER BUDGET
    public boolean isOverBudget() {

        if (totalExpenses > monthlyBudget) {
            return true;
        } else {
            return false;
        }
    }
}
