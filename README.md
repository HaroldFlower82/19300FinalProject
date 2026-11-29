# 19300 Final Project -
# Personal Expense Tracker
A simple ledger program.

## Project Goal
The goal of this project is to create a Java program that helps people track their spending habits. Users can record expenses, organize purchases, and calculate their totals.

## The Problem
I'd like to solve the problem of keeping a personal ledger so I can keep track of where my money goes.
I started keeping a ledger using a typewriter to make the activity more fun, but I realize that it is too inefficient for something that needs to be kept track of so carefully.
I'd like to create a program that allows me to log expenses, organize them by category, and view summaries of the spending.

## Tech Stack
Language: Java
Input: java.util.Scanner
Data structures: java.util.ArrayList
File storage: Java I/O (java.io)
Date management: java.time.LocalDate
Version control: Git and GitHub
Development environment: Visual Studio Code

## How It Works
![SystemsDiagram.PNG](docs/SystemsDiagram.PNG)

1. Program starts and checks to load previously saved expenses.
2. User makes a choice in a command-line menu.
3. User can add, view, or delete expenses.
4. Program calculates total spending when requested.
5. Expenses are saved to a CSV file when the program exits.

## Installation Instructions
These steps assume you're starting from a computer with nothing installed. The program runs entirely in a terminal and needs no outside libraries, accounts, or internet connection once it's downloaded.

### What you need to install
| Tool | Version | Why |
|------|---------|-----|
| Git | any recent version | to clone the repository |
| Java JDK | 25 or newer | to compile and run in terminal |

1. Install Git following the instructions at https://git-scm.com/install/
2. Install the JDK following the instructions at https://www.oracle.com/java/technologies/downloads/
3. Open your terminal and do the following
4. Clone the repository using
```
git clone https://github.com/HaroldFlower82/19300FinalProject
cd <Folder address to the cloned repository>
```
5. Compile the folder containing the .java files
```
javac Main.java
```
6. Run the program in terminal.
```
java Main
```

### Example run
The following is an example run that includes user input, including the initial "java Main" run command.
```
N:\PURDUE\CODE WORKSPACE\Tools Final> java Main
=== Personal Expense Tracker ===
Loaded 3 expense(s) from expenses.csv.

MENU:
1. Add expense
2. View expenses
3. Delete expense
4. Edit expense
5. View total
6. View totals by category
7. Exit
Enter your choice: 2

=== Current Expenses ===
1. 2024-12-12 | Lobster              | Food       |     $24.00 | his name was larry
2. 2026-11-29 | Soda                 | Beverages  |      $4.99 | That i drank
3. 2026-09-12 | Pizza                | Food       |      $6.99 | delicious

MENU:
1. Add expense
2. View expenses
3. Delete expense
4. Edit expense
5. View total
6. View totals by category
7. Exit
Enter your choice: 3

=== Current Expenses ===
1. 2024-12-12 | Lobster              | Food       |     $24.00 | his name was larry
2. 2026-11-29 | Soda                 | Beverages  |      $4.99 | That i drank
3. 2026-09-12 | Pizza                | Food       |      $6.99 | delicious
Enter the number of the expense to delete (or 0 to cancel): 4
Could not find expense with that index.

MENU:
1. Add expense
2. View expenses
3. Delete expense
4. Edit expense
5. View total
6. View totals by category
7. Exit
Enter your choice: 1

=== Add Expense ===
Name: Burger
Description: from Krusty
Amount: 52
Category: Food
Date (YYYY-MM-DD): 2026-11-29
Expense added successfully!

MENU:
1. Add expense
2. View expenses
3. Delete expense
4. Edit expense
5. View total
6. View totals by category
7. Exit
Enter your choice: 6

=== Total Spending by Category ===
Food                  $82.99
Beverages              $4.99
-------------------------------
TOTAL                 $87.98

MENU:
1. Add expense
2. View expenses
3. Delete expense
4. Edit expense
5. View total
6. View totals by category
7. Exit
Enter your choice: 7
Saved 4 expense(s) to expenses.csv.

Thank you for using the Personal Expense Tracker!
```

## MVP Scope
The first version of the program will include:
- [x] 1. Ability to add, edit, delete expenses
- [x] 2. Ability to categorize expenses
- [x] 3. Ability to calculate & display totals
- [x] 4. Ability to save expenses to a file and open the same info later.

## Chunked Build Plan
- [x] 1. Set up GitHub repository and Java project with a proper README file.
- [x] 2. Create an Expense class with defined attributes, accessor/mutator methods, and a constructor.
- [x] 3. Build a command-line menu.
- [x] 4. Implement adding/viewing expenses.
- [x] 5. Implement expense categories and deletion.
- [x] 6. Implement calculations of different totals.
- [x] 7. Add file storage and test the fully completed program.

## Future Plans (V2.0+)
Features I would like to add later but probably won't:
- [x] 1. Monthly spending summaries
2. Monthly budgets that are automatically calculated
3. Trend data that is calculated based off of your habits over time

## Demo
https://drive.google.com/drive/u/2/folders/1N-K81SjMEYiRVQWDQVuo47ycIFoalEq0

## GitHub Link
https://github.com/HaroldFlower82/19300FinalProject

![meirl.PNG](meirl.PNG)
