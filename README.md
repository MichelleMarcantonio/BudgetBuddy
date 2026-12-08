# Budget Buddy

**Developer:** Michelle Stein  
**Course:** CSI 2300 – Java Programming

## Project Description

Budget Buddy is a personal budgeting and expense tracking application developed using Java and JavaFX. The purpose of this application is to help users manage their monthly income, track expenses, monitor spending habits, and work toward financial goals.

## Application Features

- Enter monthly income and budget amounts.
- Add and remove expenses.
- Organize expenses by category.
- Calculate total expenses and remaining funds.
- Display spending by category using a pie chart.
- Create a financial goal and track savings.
- Receive feedback when spending exceeds the budget.

## Technologies Used

- Java
- JavaFX
- Apache NetBeans
- Maven

## How to Run the Application

1. Download or clone this GitHub repository.
2. Open the project in NetBeans.
3. Build the project.
4. Right-click the project and select Run Maven, then Goals.
5. Enter `javafx:run` and click OK.

## How to Use the Application

1. Enter your monthly income and budget.
2. Click Set Budget.
3. Enter an expense description, amount, and category.
4. Click Add Expense.
5. Review the budget summary and pie chart.
6. Enter a financial goal and track your savings.

## Java Classes

- **User.java:** Stores monthly income.
- **Transaction.java:** Parent class that stores transaction information.
- **Expense.java:** Child class that extends Transaction.
- **Budget.java:** Calculates expenses and remaining budget.
- **FinancialGoal.java:** Tracks financial goals and savings.
- **BudgetBuddyApp.java:** Creates the graphical user interface and connects the classes.

## Programming Concepts

This project incorporates object-oriented programming, inheritance, polymorphism, encapsulation, constructors, arrays, ArrayLists, loops, conditional statements, exception handling, and JavaFX.

## Application Limitations

The application tracks one monthly budget at a time. Information is stored while the application is running and is not permanently saved when the application closes.
