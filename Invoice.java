package holidaytravelvehicles;

import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private String invoiceID;
    private String date;
    private double negotiatedPrice;
    private double tax;
    private double licenseFee;
    private double totalAmount;
    private Customer customer;
    private Salesperson salesperson;
    private Vehicle vehicle;
    private TradeInVehicle tradeInVehicle;
    private List<Option> options = new ArrayList<>();

    public Invoice(String invoiceID, String date, double negotiatedPrice, double tax, double licenseFee,
                   Customer customer, Salesperson salesperson, Vehicle vehicle) {
        this.invoiceID = invoiceID;
        this.date = date;
        this.negotiatedPrice = negotiatedPrice;
        this.tax = tax;
        this.licenseFee = licenseFee;
        this.customer = customer;
        this.salesperson = salesperson;
        this.vehicle = vehicle;
        calculateTotal();
    }

    public void addOption(Option option) {
        options.add(option);
        calculateTotal();
    }

    private void calculateTotal() {
        double optionsCost = options.stream().mapToDouble(Option::getPrice).sum();
        this.totalAmount = negotiatedPrice + tax + licenseFee + optionsCost;
    }

    public double getTotalAmount() { return totalAmount; }
}
