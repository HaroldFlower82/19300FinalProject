import java.io.IOException;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/* Main class for the Expense Manager application. This is where the program starts.
* @author Gabriel Rodriguez
* @version 29-Nov-26
*/
public class Main {
    private static final String DATA_CSV = "expenses.csv";
    private static final ExpenseManager EXPENSE_MANAGER = new ExpenseManager();
    public static void main(String[] args) {
        IO.println("=== Personal Expense Tracker ===");
        
        try {
            int skipped = EXPENSE_MANAGER.loadFromFile(DATA_CSV);
            IO.println("Loaded " + EXPENSE_MANAGER.size() + " expense(s) from " + DATA_CSV + ".");
            if (skipped > 0) {
                IO.println("(Skipped " + skipped + " unreadable line(s).)");
            }
        } catch (IOException e) {
           IO.println("Could not read " + DATA_CSV + ": " + e.getMessage());
        }

        //Menu loop
        while (true) {
            printMenu();
            String choice = IO.readln("Enter your choice: ");
            if (choice == null) {
                IO.println("\nPlease enter a number from 1 - 8.");
            }

            if (choice.equals("1")) {
                addExpense();
            } else if (choice.equals("2")) {
                viewExpenses();
            } else if (choice.equals("3")) {
                deleteExpense();
            } else if (choice.equals("4")) {
                editExpense();
            } else if (choice.equals("5")) {
                viewFullTotal();
            } else if (choice.equals("6")) {
                viewCategoricalTotal();
            } else if (choice.equals("7")) {
                monthlySummaries();
            } else if (choice.equals("8")) {
                break;
            } else {
                IO.println("\nPlease enter a number from 1 - 8.");
            }
        }

        try {
            EXPENSE_MANAGER.saveToFile(DATA_CSV);
            IO.println("Saved " + EXPENSE_MANAGER.size() + " expense(s) to " + DATA_CSV + ".");
        } catch (IOException e) {
            IO.println("ERROR: could not save expenses: " + e.getMessage());
        }

        IO.println("\nThank you for using the Personal Expense Tracker!");
    }
    
    //Menu method
    private static void printMenu() {
        IO.println("\nMENU:");
        IO.println("1. Add expense");
        IO.println("2. View expenses");
        IO.println("3. Delete expense");
        IO.println("4. Edit expense");
        IO.println("5. View total");
        IO.println("6. View totals by category");
        IO.println("7. View totals by month");
        IO.println("8. Exit");
    }

    //Adds an expense to the ledger
    private static void addExpense() {
        IO.println("\n=== Add Expense ===");
        String name = promptGeneral("Name: ");
        String description = promptGeneral("Description: ");
        double amount = promptDouble("Amount: ");
        String category = promptGeneral("Category: ");
        LocalDate date = promptDate("Date (YYYY-MM-DD): ", LocalDate.now());

        EXPENSE_MANAGER.addExpense(new Expense(name, description, amount, category, date));
        IO.println("Expense added successfully!");
    }

    //Views all expenses currently in the ledger
    private static void viewExpenses() {
        IO.println("\n=== Current Expenses ===");
        if (EXPENSE_MANAGER.size() == 0) {
            IO.println("No expenses recorded.");
            return;
        }
        int i = 1;
        for (Expense e : EXPENSE_MANAGER.getAllExpenses()) {
            IO.println(String.format("%d. %s", i, e.toString()));
            i++;
        }
    }

    //Delete an expense
    private static void deleteExpense() {
        if (EXPENSE_MANAGER.size() == 0) {
            IO.println("\nNo expenses to delete.");
            return;
        }

        viewExpenses();
        int userChoice = promptInteger("Enter the number of the expense to delete (or 0 to cancel): ");
        if (userChoice == 0) {
            IO.println("Deletion cancelled.");
            return;
        }

        Expense e = EXPENSE_MANAGER.getExpense(userChoice);
        if (e == null) {
            IO.println("Could not find expense with that index.");
            return;
        }

        EXPENSE_MANAGER.deleteExpense(userChoice);
        IO.println("Expense deleted successfully!");
    }
    //Edit an expense
    private static void editExpense() {
        if (EXPENSE_MANAGER.size() == 0) {
            IO.println("\nNo expenses to edit.");
            return;
        }
        viewExpenses();
        int userChoice = promptInteger("Enter the number of the expense to edit (or 0 to cancel): ");
        if (userChoice == 0) {
            IO.println("Edit cancelled.");
            return;
        }

        Expense e = EXPENSE_MANAGER.getExpense(userChoice);
        if (e == null) {
            IO.println("Could not find expense with that index.");
            return;
        }
        IO.println("Press enter to maintain value for current field.");

        //Modify expense fields
        String newName = promptGeneral("Name [" + e.getName() + "]: ");
        if (!newName.equals("Empty")) {
            e.setName(newName);
        }

        String newDescription = promptGeneral("Description [" + e.getDescription() + "]: ");
        if (!newDescription.equals("Empty")) {
            e.setDescription(newDescription);
        }

        double newAmount = promptDouble("Amount [" + e.getAmount() + "]: ");
        if (newAmount != 0.0) {
            e.setAmount(newAmount);
        }

        String newCategory = promptGeneral("Category [" + e.getCategory() + "]: ");
        if (!newCategory.equals("Empty")) {
            e.setCategory(newCategory);
        }

        LocalDate newDate = promptDate("Date [" + e.getDate() + "]: ", e.getDate());
        e.setDate(newDate);

        IO.println("Expense updated successfully!");
    }
    
    //View total of all expenses
    private static void viewFullTotal() {
        IO.println("\n=== Total Spending ===");
        double total = EXPENSE_MANAGER.calculateTotal();
        IO.println(Expense.formatCurrency(total));
    }

    //View total of expenses in a category
    private static void viewCategoricalTotal() {
        IO.println("\n=== Total Spending by Category ===");
        if (EXPENSE_MANAGER.size() == 0) {
            IO.println("\nNo expenses recorded yet.");
            return;
        }

        ArrayList<String> categories = new ArrayList<>();
        ArrayList<Double> totals = new ArrayList<>();
        for (Expense e : EXPENSE_MANAGER.getAllExpenses()) {
            int index = findCategory(categories, e.getCategory());
            if (index == -1) {
                categories.add(e.getCategory());
                totals.add(e.getAmount());
            } else {
                totals.set(index, totals.get(index) + e.getAmount());
            }
        }

        for (int i = 0; i < categories.size(); i++) {
            IO.println(String.format("%-15s %12s", categories.get(i), Expense.formatCurrency(totals.get(i))));
        }
        IO.println("-------------------------------");
        IO.println(String.format("%-15s %12s", "TOTAL", Expense.formatCurrency(EXPENSE_MANAGER.calculateTotal())));
    }

    private static void monthlySummaries() {
        IO.println("\n=== Total Spending by Month ===");
        if (EXPENSE_MANAGER.size() == 0) {
            IO.println("\nNo expenses recorded yet.");
            return;
        }

        ArrayList<YearMonth> months = EXPENSE_MANAGER.getMonthsWithExpenses();
        for (YearMonth month : months) {
            double total = EXPENSE_MANAGER.calculateMonthTotal(month);
            int expenseCount = EXPENSE_MANAGER.getExpensesInMonth(month).size();
            IO.println(String.format("%-10s %12s (%d expense(s))",
            month, Expense.formatCurrency(total),expenseCount));
        }
        IO.println("----------------------------");
        IO.println(String.format("%-10s %12s", "TOTAL", Expense.formatCurrency(EXPENSE_MANAGER.calculateTotal())));
    }

    //Prompts for user input facilitation
    private static String promptGeneral(String prompt) {
        while (true) {
            String txt = IO.readln(prompt);
            if (txt == null || txt.isEmpty()) {
                return "Empty";
            } else {
                return txt;
            }
        }
    }

    private static double promptDouble(String prompt) {
        while (true) {
            String txt = IO.readln(prompt);
            if (txt == null) {
                return 0.0;
            }
            txt = txt.replace("$", "").replace(",", "");
            try {
                double amount = Double.parseDouble(txt);
                if (amount >= 0) {
                    return amount;
                } else {
                    IO.println("Amount cannot be negative. Please try again.");
                }
            } catch (NumberFormatException e) {
                IO.println("Invalid number. Please try again.");
            }
        }
    }

    private static int promptInteger(String prompt) {
        while (true) {
            String txt = IO.readln(prompt);
            if (txt == null) {
                return 0;
            }
            try {
                int amount = Integer.parseInt(txt);
                if (amount >= 0) {
                    return amount;
                } else {
                    IO.println("Amount cannot be negative. Please try again.");
                }
            } catch (NumberFormatException e) {
                IO.println("Invalid number. Please try again.");
            }
        }
    }

    private static LocalDate promptDate(String prompt, LocalDate defaultDate) {
        while (true) {
            String txt = IO.readln(prompt);
            if (txt == null || txt.isEmpty()) {
                return defaultDate;
            }
            try {
                return LocalDate.parse(txt);
            } catch (DateTimeParseException e) {
                IO.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
    }

    //Find a category in the list
    private static int findCategory(ArrayList<String> categories, String category) {
        for (int i = 0; i < categories.size(); i++) {
            if (categories.get(i).equalsIgnoreCase(category)) {
                return i;
            }
        }
        return -1;
    }
}