class Expense {
    private String name;
    private String location;
    private String date;
    private int amount;

    public Expense(String name, String location, String date, int amount) {
        this.name = name;
        this.location = location;
        this.date = date;
        this.amount = amount;
    }

    public String getName(){
        return name;
    }
    public String getLocation(){
        return location;
    }
    public String getDate(){
        return date;
    }
    public int getAmount(){
        return amount;
    }

}
