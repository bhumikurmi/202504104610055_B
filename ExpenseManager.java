import java.util.ArrayList;
import java.util.List;
public class ExpenseManager {
    private List<Expense> expenses = new ArrayList<>();
    private int idCounter = 1;
    public void addExpense(String title, double amount) {
        Expense expense = new Expense(idCounter++, title, amount);
        expenses.add(expense);
        System.out.println("Expense added successfully!");
    }
    public void viewExpenses() {
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }
        for (Expense e : expenses) {
            System.out.println(e);
        }
    }
    public void updateExpense(int id, String newTitle, double newAmount) {
        for (Expense e : expenses) {
            if (e.getId() == id) {
                e.setTitle(newTitle);
                e.setAmount(newAmount);
                System.out.println("Expense updated!");
                return;
            }
        }
        System.out.println("Expense not found.");
    }
    public void deleteExpense(int id) {
        expenses.removeIf(e -> e.getId() == id);
        System.out.println("Expense deleted (if existed).");
    }
}