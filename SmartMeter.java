public class SmartMeter {

    // Private fields
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    // Cost per litre
    private static final double COST_PER_LITRE = 50.0;

    // Constructor
    public SmartMeter(String meterId, double creditBalance) {
        this.meterId = meterId;
        this.creditBalance = creditBalance;
        this.valveOpen = true;
    }

    // Load token
    public double loadToken(double amount) {
        creditBalance += amount;

        if (!valveOpen) {
            valveOpen = true;
        }

        return creditBalance;
    }

    // Record consumption
    public boolean recordConsumption(double litres) {

        double cost = litres * COST_PER_LITRE;

        if (cost > creditBalance) {
            creditBalance = 0;
            valveOpen = false;
            return false;
        }

        creditBalance -= cost;

        if (creditBalance <= 0) {
            creditBalance = 0;
            valveOpen = false;
        }

        return true;
    }

    // Getters

    public String getMeterId() {
        return meterId;
    }

    public double getCreditBalance() {
        return creditBalance;
    }

    public boolean isValveOpen() {
        return valveOpen;
    }
}