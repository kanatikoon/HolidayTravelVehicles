package holidaytravelvehicles;

public class Vehicle {
    private String vehicleSerialNo;
    private String name;
    private String model;
    private int year;
    private String manufacturer;
    private double baseCost;

    public Vehicle(String vehicleSerialNo, String name, String model, int year, String manufacturer, double baseCost) {
        this.vehicleSerialNo = vehicleSerialNo;
        this.name = name;
        this.model = model;
        this.year = year;
        this.manufacturer = manufacturer;
        this.baseCost = baseCost;
    }

    // Getters
    public String getVehicleSerialNo() { return vehicleSerialNo; }
    public String getName() { return name; }
    public String getModel() { return model; }
    public int getYear() { return year; }
    public String getManufacturer() { return manufacturer; }
    public double getBaseCost() { return baseCost; }

    @Override
    public String toString() {
        return "Vehicle Info:\n" +
               "Serial No: " + vehicleSerialNo + "\n" +
               "Name: " + name + "\n" +
               "Model: " + model + "\n" +
               "Year: " + year + "\n" +
               "Manufacturer: " + manufacturer + "\n" +
               "Base Cost: $" + baseCost;
    }
}
