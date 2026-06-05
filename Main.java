import java.util.*;
import java.io.File;

public class Main {

    public static Scanner sc = new Scanner(System.in);

    enum MainMenu {
        EXPENSES_OPERATION,
        VIEW_EXPENSES,
        LOGOUT
    }

    enum OperationMenu {
        ADD,
        DELETE,
        BACK
    }

    enum ViewExpensesMenu {
        SEARCHING,
        ALL,
        BACK
    }

    enum ExpensesTypeMenu {
        STUDY,
        WEAR,
        EATING
    }

    public static void printExpensesTypeMenu() {
        System.out.println("\nChose Any one Type ");
        System.out.println("1.Study");
        System.out.println("2.Wear");
        System.out.println("3.Eating");
        System.out.print("Press Number : ");
    }

    public static void main(String[] args) {

        System.out.println("\n\n############## Welcome in Expenses Tracking System ########### ");

        String studyFile = "StudyExpenses.txt";
        String wearFile = "WearExpenses.txt";
        String eatingFile = "EatingExpenses.txt";

        File f1 = new File(studyFile);
        File f2 = new File(wearFile);
        File f3 = new File(eatingFile);

        if (!f1.exists() || !f2.exists() || !f3.exists()) {
            try {
                f1.createNewFile();
                f2.createNewFile();
                f3.createNewFile();
            } catch (Exception e) {
                System.out.println("Error in  File Creation " + e.getMessage());
                System.out.println("Please Run Code Again ");
                return;
            }
        }

        Study study = new Study(studyFile);
        study.loadFromFile();

        Wear wear = new Wear(wearFile);
        wear.loadFromFile();

        Eating eating = new Eating(eatingFile);
        eating.loadFromFile();

        while (true) {

            MainMenu mainMenuInput;

            System.out.println("\nFunctionality  ");
            System.out.println("1. Expenses Operations");
            System.out.println("2. View Expenses ");
            System.out.println("3. Logout ");
            System.out.print("Press Number : ");

            try {
                int numInput = sc.nextInt();
                Main.sc.nextLine();
                mainMenuInput = MainMenu.values()[numInput - 1];
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid Choice. Enter 1 or 2 or 3");
                continue;
            } catch (InputMismatchException e) {
                System.out.println("Please Enter a Number.");
                Main.sc.nextLine();
                continue;
            }

            if (mainMenuInput.equals(MainMenu.EXPENSES_OPERATION)) {
                while (true) {
                    OperationMenu operationInput;

                    System.out.println("\nSelect Operation");
                    System.out.println("1.Add");
                    System.out.println("2.Delete");
                    System.out.println("3.Back");
                    System.out.print("Press Number : ");

                    try {
                        int numInput = sc.nextInt();
                        Main.sc.nextLine();
                        operationInput = OperationMenu.values()[numInput - 1];
                    } catch (ArrayIndexOutOfBoundsException e) {
                        System.out.println("Invalid Choice. Enter 1 or 2 or 3");
                        continue;
                    } catch (InputMismatchException e) {
                        System.out.println("Please Enter a Number.");
                        Main.sc.nextLine();
                        continue;
                    }

                    if (operationInput.equals(OperationMenu.ADD)) {

                        ExpensesTypeMenu categoryInput;

                        Main.printExpensesTypeMenu();

                        try {
                            int numInput = sc.nextInt();
                            Main.sc.nextLine();
                            categoryInput = ExpensesTypeMenu.values()[numInput - 1];
                        } catch (ArrayIndexOutOfBoundsException e) {
                            System.out.println("Invalid Choice. Enter 1 or 2 or 3");
                            continue;
                        } catch (InputMismatchException e) {
                            System.out.println("Please Enter a Number.");
                            Main.sc.nextLine();
                            continue;
                        }

                        if (categoryInput.equals(ExpensesTypeMenu.STUDY)) {
                            study.add();
                        } else if (categoryInput.equals(ExpensesTypeMenu.WEAR)) {
                            wear.add();
                        } else if (categoryInput.equals(ExpensesTypeMenu.EATING)) {
                            eating.add();
                        } else {
                            System.out.println("Invalid Expenses Type");
                            continue;
                        }

                    } else if (operationInput.equals(OperationMenu.DELETE)) {
                        ExpensesTypeMenu categoryInput;

                        Main.printExpensesTypeMenu();

                        try {
                            int numInput = sc.nextInt();
                            Main.sc.nextLine();
                            categoryInput = ExpensesTypeMenu.values()[numInput - 1];
                        } catch (ArrayIndexOutOfBoundsException e) {
                            System.out.println("Invalid Choice. Enter 1 or 2 or 3");
                            continue;
                        } catch (InputMismatchException e) {
                            System.out.println("Please Enter a Number.");
                            Main.sc.nextLine();
                            continue;
                        }

                        if (categoryInput.equals(ExpensesTypeMenu.STUDY)) {
                            study.del();
                        } else if (categoryInput.equals(ExpensesTypeMenu.WEAR)) {
                            wear.del();
                        } else if (categoryInput.equals(ExpensesTypeMenu.EATING)) {
                            eating.del();
                        } else {
                            System.out.println("Invalid Expenses Type");
                        }

                    } else if (operationInput.equals(OperationMenu.BACK)) {
                        break;
                    }
                }
            }

            else if (mainMenuInput.equals(MainMenu.VIEW_EXPENSES)) {
                while (true) {
                    ViewExpensesMenu viewInput;

                    System.out.println("\nSelect ");
                    System.out.println("1. Searching");
                    System.out.println("2. All Expenses");
                    System.out.println("3. Back");
                    System.out.print("Press Number : ");

                    try {
                        int numInput = sc.nextInt();
                        Main.sc.nextLine();
                        viewInput = ViewExpensesMenu.values()[numInput - 1];
                    } catch (ArrayIndexOutOfBoundsException e) {
                        System.out.println("Invalid Choice. Enter 1 or 2 or 3");
                        continue;
                    } catch (InputMismatchException e) {
                        System.out.println("Please Enter a Number.");
                        Main.sc.nextLine();
                        continue;
                    }

                    if (viewInput.equals(ViewExpensesMenu.SEARCHING)) {

                        ExpensesTypeMenu categoryChoice;

                        Main.printExpensesTypeMenu();

                        try {
                            int numInput = sc.nextInt();
                            Main.sc.nextLine();
                            categoryChoice = ExpensesTypeMenu.values()[numInput - 1];
                        } catch (ArrayIndexOutOfBoundsException e) {
                            System.out.println("Invalid Choice. Enter 1 or 2 or 3");
                            continue;
                        } catch (InputMismatchException e) {
                            System.out.println("Please Enter a Number.");
                            Main.sc.nextLine();
                            continue;
                        }

                        if (categoryChoice.equals(ExpensesTypeMenu.STUDY)) {
                            study.viewByDate();
                        } else if (categoryChoice.equals(ExpensesTypeMenu.WEAR)) {
                            wear.viewByDate();
                        } else if (categoryChoice.equals(ExpensesTypeMenu.EATING)) {
                            eating.viewByDate();
                        } else {
                            System.out.println("Invalid Expenses Type");
                        }

                    } else if (viewInput.equals(ViewExpensesMenu.ALL)) {
                        ExpenseFileReader rw = new ExpenseFileReader();
                        rw.readData(studyFile, wearFile, eatingFile);
                    } else if (viewInput.equals(ViewExpensesMenu.BACK)) {
                        break;
                    } else {
                        System.out.println("Invalid Choice Select . Try Again");
                        continue;
                    }
                }

            }

            else if (mainMenuInput.equals(MainMenu.LOGOUT)) {
                break;
            }

        }

    }

}