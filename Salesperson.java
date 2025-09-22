package holidaytravelvehicles;

public class Salesperson {
    private String salespersonID;
    private String name;
    private String phone;

    public Salesperson(String salespersonID, String name, String phone) {
        this.salespersonID = salespersonID;
        this.name = name;
        this.phone = phone;
    }

    // Getters
    public String getSalespersonID() { return salespersonID; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
}
