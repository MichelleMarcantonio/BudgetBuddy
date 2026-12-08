/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.budgetbuddy;

public class User {

    //DECLARE VARIABLE
    private double monthlyIncome;

    //CREATE CONSTRUCTOR
    public User() {
        monthlyIncome = 0;
    }

    //SET MONTHLY INCOME
    public void setIncome(double monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    //GET MONTHLY INCOME
    public double getIncome() {
        return monthlyIncome;
    }
}
