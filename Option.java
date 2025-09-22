package holidaytravelvehicles;

public class Option {
    private String optionCode;
    private String description;
    private double price;

    public Option(String optionCode, String description, double price) {
        this.optionCode = optionCode;
        this.description = description;
        this.price = price;
    }

    // Getters
    public String getOptionCode() { return optionCode; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
}
