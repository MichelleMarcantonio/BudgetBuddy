/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */



package com.mycompany.budgetbuddy;

public class FinancialGoal {

    //DECLARE VARIABLES
    private String goalName;
    private double goalAmount;
    private double amountSaved;

    //CREATE CONSTRUCTOR
    public FinancialGoal() {
        goalName = "";
        goalAmount = 0;
        amountSaved = 0;
    }

    //SET FINANCIAL GOAL
    public void setGoal(String goalName, double goalAmount) {
        this.goalName = goalName;
        this.goalAmount = goalAmount;
        amountSaved = 0;
    }

    //GET GOAL NAME
    public String getGoalName() {
        return goalName;
    }

    //GET GOAL AMOUNT
    public double getGoalAmount() {
        return goalAmount;
    }

    //ADD SAVINGS
    public void addSavings(double amount) {
        amountSaved = amountSaved + amount;
    }

    //GET AMOUNT SAVED
    public double getAmountSaved() {
        return amountSaved;
    }

    //CALCULATE AMOUNT REMAINING
    public double getAmountRemaining() {

        if (amountSaved >= goalAmount) {
            return 0;
        } else {
            return goalAmount - amountSaved;
        }
    }

    //CHECK IF GOAL WAS REACHED
    public boolean goalReached() {
        return goalAmount > 0 && amountSaved >= goalAmount;
    }
}
