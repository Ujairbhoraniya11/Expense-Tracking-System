import java.util.*;
import java.time.LocalDate;
import java.nio.file.*;

class ExpenseManager {
    protected String fileName;

    public ExpenseManager(String fileName) {
        this.fileName = fileName;
    }

    public ExpenseManager() {

    }

    ArrayList<Expense> expenseList = new ArrayList<>();

    public void loadFromFile() {
        try {
            List<String> lines = Files.readAllLines(Path.of(fileName));

            for (String line : lines) {
                String parts[] = line.split(",");

                String name = parts[0];
                String location = parts[1];
                String date = parts[2];
                int amount = Integer.parseInt(parts[3]);

                Expense expense  = new Expense(name, location, date, amount);
                expenseList.add(expense );
            }
        } catch (Exception e) {
            System.out.println("Error loadFromFile Method " + e.getMessage());
        }
    }

    public void addExpense(String name, String location, String date, int amount) {
        Expense expense = new Expense(name, location, date, amount);
        expenseList.add(expense);

        try {
            Files.writeString(
                    Path.of(fileName),
                    name + "," + location + "," + date + "," + amount + "\n",
                    StandardOpenOption.APPEND);
            System.out.println("\nExpenses Added Successfully.");
        } catch (Exception e) {
            System.out.println("Error in Add Method : " + e.getMessage());
        }
    }

    public void deleteByDate(String targetDate) {
        
        
        if(expenseList.removeIf(ex -> ex.getDate().equals(targetDate))){
            try {
                StringBuilder fileContent = new StringBuilder();
                for (Expense expense : expenseList) {
                    fileContent.append(
                            expense.getName() + "," + expense.getLocation() + "," + expense.getDate() + "," + expense.getAmount());
                    fileContent.append("\n");
                }
    
                Files.writeString(Path.of(fileName), fileContent.toString());
                System.out.println("\nExpenses Delete Successfully.");
    
            } catch (Exception e) {
                System.out.println("Error in del Method : " + e.getMessage());
            }
           
        }
        else {
            System.out.println("\nNo Expenses Are Avilable for Date : "+targetDate);
        }

    }

    public String askDate() {

        LocalDate parsedDate = null;
        while (true) {
        
            System.out.print("Enter Expenses bought Date(YYYY-MM-DD) : ");
            String dateInput = Main.sc.nextLine();
        
            try {
                parsedDate = LocalDate.parse(dateInput);
                break;
            } catch (Exception e) {
                System.out.println("Invalid Date Format Use YYYY-MM-dd (e.g. 2024-12-01) ");
                continue;
        
            }
        }
        
        String date = parsedDate.toString();
        return date;
    }

    public int askAmount() {
        
        int amount = 0;
        
        while (true) {
        
            System.out.print("Enter Amount : ");
            String amountInput = Main.sc.nextLine();
        
            try {
                amount = Integer.parseInt(amountInput);
        
                if (amount <= 0) {
                    System.out.println("Amount Must be Greater Than 0. Try Again.");
                    continue;
                }
        
                break;
            } catch (NumberFormatException e) {
                System.out.println("Invalid Amount. Please Enter A Number ");
                continue;
            }
        }
        
        return amount;
    }

    public void showExpensesByDate(String targetDate) {

        boolean matchFound = false;
        
        for (Expense expense  : expenseList) {
        
            if (expense .getDate().equals(targetDate)) {
                System.out.println("Expenses Name     : " + expense .getName());
                System.out.println("Expenses Location : " + expense .getLocation());
                System.out.println("Expenses Date     : " + expense .getDate());
                System.out.println("Expenses Amount   : " + expense .getAmount());
                matchFound = true;
            }
        }
        
        if (!matchFound) {
            System.out.println("No Expenses Found For Date : " + targetDate);
        }
    }

}
