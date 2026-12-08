/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package com.mycompany.budgetbuddy;

//IMPORT ARRAYLIST
//Allows the program to store multiple expenses
import java.util.ArrayList;

//IMPORT JAVAFX LIBRARIES
//Allows the program to create a graphical user interface
import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.chart.PieChart;
import javafx.geometry.Insets;

public class BudgetBuddyApp extends Application {

    //CREATE OBJECTS
    private User user = new User();
    private Budget budget = new Budget();
    private FinancialGoal goal = new FinancialGoal();

    //CREATE ARRAYLIST
    //Stores expenses entered by the user
    private ArrayList<Transaction> expenses = new ArrayList<>();

    //CREATE ARRAY
    //Stores the different expense categories
    private String[] categories = {
        "Housing", "Utilities", "Food",
        "Transportation", "Entertainment", "Other"
    };

    //CREATE LABELS
    private Label summaryLabel = new Label();
    private Label feedbackLabel = new Label();
    private Label goalLabel = new Label("No goal set.");

    //CREATE LIST VIEW
    private ListView<String> expenseList = new ListView<>();

    //CREATE PIE CHART
    private PieChart chart = new PieChart();

    @Override
    public void start(Stage stage) {

        //SET WINDOW TITLE
        stage.setTitle("Budget Buddy");

        //CREATE MONTHLY INFORMATION SECTION
        Label monthlyHeading = new Label("Monthly Information");

        TextField incomeField = new TextField();
        incomeField.setPromptText("Monthly Income");

        TextField budgetField = new TextField();
        budgetField.setPromptText("Monthly Budget");

        Button budgetButton = new Button("Set Budget");

        //SET INCOME AND BUDGET
        //Runs when the button is clicked
        budgetButton.setOnAction(event -> {

            try {
                double income = Double.parseDouble(incomeField.getText());
                double budgetAmount = Double.parseDouble(budgetField.getText());

                //CHECK IF AMOUNTS ARE VALID
                if (income >= 0 && budgetAmount >= 0
                        && Double.isFinite(income)
                        && Double.isFinite(budgetAmount)) {

                    user.setIncome(income);
                    budget.setBudget(budgetAmount);

                    updateSummary();

                } else {
                    showMessage("Please enter valid amounts.");
                }

            } catch (NumberFormatException e) {
                showMessage("Please enter numbers for income and budget.");
            }
        });

        //CREATE EXPENSE SECTION
        Label expenseHeading = new Label("Add Expense");

        TextField descriptionField = new TextField();
        descriptionField.setPromptText("Description");

        TextField amountField = new TextField();
        amountField.setPromptText("Amount");

        //CREATE DROPDOWN MENU
        ComboBox<String> categoryBox = new ComboBox<>();

        //ADD CATEGORIES TO DROPDOWN MENU
        for (String category : categories) {
            categoryBox.getItems().add(category);
        }

        categoryBox.setValue("Food");

        //CREATE EXPENSE BUTTONS
        Button addButton = new Button("Add Expense");
        Button removeButton = new Button("Remove Expense");

        //ADD EXPENSE
        addButton.setOnAction(event -> {

            try {
                String description = descriptionField.getText();
                double amount = Double.parseDouble(amountField.getText());
                String category = categoryBox.getValue();

                //CHECK IF EXPENSE INFORMATION IS VALID
                if (description.trim().isEmpty() || amount <= 0
                        || !Double.isFinite(amount)) {

                    showMessage("Please enter a description and valid amount.");

                } else {

                    //CREATE EXPENSE OBJECT
                    Transaction expense = new Expense(
                            description, amount, category);

                    //ADD EXPENSE TO ARRAYLIST
                    expenses.add(expense);

                    //ADD AMOUNT TO TOTAL EXPENSES
                    budget.addExpense(amount);

                    //DISPLAY EXPENSE IN LIST
                    expenseList.getItems().add(
                            expense.displayTransaction());

                    //CLEAR TEXT FIELDS
                    descriptionField.clear();
                    amountField.clear();

                    //UPDATE SUMMARY AND PIE CHART
                    updateSummary();
                    updateChart();
                }

            } catch (NumberFormatException e) {
                showMessage("Please enter a valid expense amount.");
            }
        });

        //REMOVE EXPENSE
        removeButton.setOnAction(event -> {

            //GET SELECTED EXPENSE
            int index = expenseList.getSelectionModel().getSelectedIndex();

            if (index >= 0) {

                //GET EXPENSE FROM ARRAYLIST
                Transaction expense = expenses.get(index);

                //SUBTRACT EXPENSE FROM TOTAL
                budget.removeExpense(expense.getAmount());

                //REMOVE EXPENSE FROM ARRAYLIST AND LIST VIEW
                expenses.remove(index);
                expenseList.getItems().remove(index);

                //UPDATE SUMMARY AND PIE CHART
                updateSummary();
                updateChart();

            } else {
                showMessage("Please select an expense to remove.");
            }
        });

        //SET SIZE OF EXPENSE LIST
        expenseList.setPrefHeight(120);

        //CREATE BUDGET SUMMARY SECTION
        Label summaryHeading = new Label("Budget Summary");

        //SET PIE CHART TITLE AND SIZE
        chart.setTitle("Spending by Category");
        chart.setPrefSize(350, 250);

        //CREATE FINANCIAL GOAL SECTION
        Label goalHeading = new Label("Financial Goal");

        TextField goalNameField = new TextField();
        goalNameField.setPromptText("Goal Name");

        TextField goalAmountField = new TextField();
        goalAmountField.setPromptText("Goal Amount");

        Button goalButton = new Button("Set Goal");

        //SET FINANCIAL GOAL
        goalButton.setOnAction(event -> {

            try {
                String goalName = goalNameField.getText();
                double goalAmount = Double.parseDouble(goalAmountField.getText());

                //CHECK IF GOAL INFORMATION IS VALID
                if (goalName.trim().isEmpty() || goalAmount <= 0
                        || !Double.isFinite(goalAmount)) {

                    showMessage("Please enter a goal name and valid amount.");

                } else {

                    goal.setGoal(goalName, goalAmount);
                    updateGoal();
                }

            } catch (NumberFormatException e) {
                showMessage("Please enter a valid goal amount.");
            }
        });

        //CREATE SAVINGS SECTION
        TextField savingsField = new TextField();
        savingsField.setPromptText("Amount Saved");

        Button savingsButton = new Button("Add Savings");

        //ADD SAVINGS
        savingsButton.setOnAction(event -> {

            try {
                double savings = Double.parseDouble(savingsField.getText());

                //CHECK IF A GOAL HAS BEEN SET
                if (goal.getGoalAmount() == 0) {

                    showMessage("Please set a financial goal first.");

                } else if (savings <= 0 || !Double.isFinite(savings)) {

                    showMessage("Please enter a valid savings amount.");

                } else {

                    goal.addSavings(savings);
                    savingsField.clear();
                    updateGoal();
                }

            } catch (NumberFormatException e) {
                showMessage("Please enter a valid savings amount.");
            }
        });

        //CREATE HORIZONTAL LAYOUTS
        //HBox places items next to each other
        HBox monthlyFields = new HBox(10,
                incomeField, budgetField, budgetButton);

        HBox expenseFields = new HBox(10,
                descriptionField, amountField, categoryBox);

        HBox expenseButtons = new HBox(10,
                addButton, removeButton);

        HBox goalFields = new HBox(10,
                goalNameField, goalAmountField, goalButton);

        HBox savingsFields = new HBox(10,
                savingsField, savingsButton);

        //CREATE SUMMARY LAYOUT
        VBox summaryBox = new VBox(10,
                summaryHeading, summaryLabel, feedbackLabel);

        HBox summarySection = new HBox(20,
                summaryBox, chart);

        //CREATE VERTICAL LAYOUT
        //VBox places items underneath each other
        VBox layout = new VBox(10);

        layout.setPadding(new Insets(15));

        //ADD ITEMS TO LAYOUT
        layout.getChildren().addAll(
                monthlyHeading,
                monthlyFields,
                new Separator(),
                expenseHeading,
                expenseFields,
                expenseButtons,
                expenseList,
                new Separator(),
                summarySection,
                new Separator(),
                goalHeading,
                goalFields,
                savingsFields,
                goalLabel
        );

        //DISPLAY STARTING SUMMARY
        updateSummary();

        //CREATE SCROLL PANE
        //Allows the user to scroll if needed
        ScrollPane scrollPane = new ScrollPane(layout);
        scrollPane.setFitToWidth(true);

        //CREATE SCENE
        Scene scene = new Scene(scrollPane, 700, 750);

        //DISPLAY WINDOW
        stage.setScene(scene);
        stage.show();
    }

    //UPDATE BUDGET SUMMARY
    private void updateSummary() {

        //CALCULATE REMAINING INCOME
        double remainingIncome =
                user.getIncome() - budget.getTotalExpenses();

        //DISPLAY BUDGET INFORMATION
        summaryLabel.setText(
                "Monthly Income: $" + String.format("%.2f", user.getIncome())
                + "\nMonthly Budget: $" + String.format("%.2f", budget.getBudget())
                + "\nTotal Expenses: $" + String.format("%.2f", budget.getTotalExpenses())
                + "\nRemaining Income: $" + String.format("%.2f", remainingIncome)
                + "\nRemaining Budget: $" + String.format("%.2f", budget.getRemainingBudget())
        );

        //CHECK IF USER IS OVER BUDGET
        if (remainingIncome < 0) {
            feedbackLabel.setText("Your expenses exceed your income.");

        } else if (budget.isOverBudget()) {
            feedbackLabel.setText("You are over your budget.");

        } else {
            feedbackLabel.setText("You are within your budget.");
        }
    }

    //UPDATE PIE CHART
    private void updateChart() {

        //CLEAR PREVIOUS CHART DATA
        chart.getData().clear();

        //LOOP THROUGH EACH CATEGORY
        for (String category : categories) {

            double total = 0;

            //LOOP THROUGH EACH EXPENSE
            for (Transaction expense : expenses) {

                //CHECK IF CATEGORIES MATCH
                if (expense.getCategory().equals(category)) {
                    total = total + expense.getAmount();
                }
            }

            //ADD CATEGORY AND TOTAL TO PIE CHART
            if (total > 0) {
                chart.getData().add(new PieChart.Data(category, total));
            }
        }
    }

    //UPDATE FINANCIAL GOAL
    private void updateGoal() {

        goalLabel.setText(
                "Goal: " + goal.getGoalName()
                + "\nGoal Amount: $" + String.format("%.2f", goal.getGoalAmount())
                + "\nAmount Saved: $" + String.format("%.2f", goal.getAmountSaved())
                + "\nAmount Remaining: $" + String.format("%.2f", goal.getAmountRemaining())
        );

        //CHECK IF GOAL WAS REACHED
        if (goal.goalReached()) {
            goalLabel.setText(goalLabel.getText()
                    + "\nCongratulations! You reached your goal!");
        }
    }

    //DISPLAY MESSAGE
    //Creates a popup message for the user
    private void showMessage(String message) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Budget Buddy");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    //CREATE MAIN METHOD
    //Launches the JavaFX application
    public static void main(String[] args) {
        launch(args);
    }
}
