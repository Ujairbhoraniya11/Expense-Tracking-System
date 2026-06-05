
class Study extends ExpenseManager implements ExpenseOperations {

    public Study(String fileName) {
        super(fileName);
    }

    public void add() {
        System.out.print("Enter Expenses Name : ");
        String name = Main.sc.nextLine();
        System.out.print("Enter Expenses bought Location : ");
        String location = Main.sc.nextLine();

        String date = super.askDate();
        int amount = super.askAmount();

        super.addExpense(name, location, date, amount);
    }

    public void del() {

        String targetDate = super.askDate();

        super.deleteByDate(targetDate);
    }

    public void viewByDate() {

        String targetDate = super.askDate();

        super.showExpensesByDate(targetDate);

    }
}