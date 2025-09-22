package holidaytravelvehicles;

public class TradeInVehicle {
    private String tradeInSerialNo;
    private String make;
    private String model;
    private int year;

    public TradeInVehicle(String tradeInSerialNo, String make, String model, int year) {
        this.tradeInSerialNo = tradeInSerialNo;
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // Getters
    public String getTradeInSerialNo() { return tradeInSerialNo; }
    public String getMake() { return make; }
    public String getModel() { return model; }
    public int getYear() { return year; }
}




