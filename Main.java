public class Main {

    public static void main(String[] args) {

        // Create a SmartMeter object
        SmartMeter meter = new SmartMeter("M101", 200.0);

        // Display initial status
        System.out.println("===== SMART WATER METER =====");
        System.out.println("Meter ID: " + meter.getMeterId());
        System.out.println("Initial Credit: UGX " + meter.getCreditBalance());
        System.out.println("Valve Open: " + meter.isValveOpen());

        // Record water consumption
        boolean result = meter.recordConsumption(2.0); // Cost = 100

        System.out.println("\nAfter consuming 2 litres:");
        System.out.println("Water Dispensed: " + result);
        System.out.println("Remaining Credit: UGX " + meter.getCreditBalance());
        System.out.println("Valve Open: " + meter.isValveOpen());

        // Consume more water than the remaining credit
        result = meter.recordConsumption(3.0); // Cost = 150

        System.out.println("\nAfter consuming another 3 litres:");
        System.out.println("Water Dispensed: " + result);
        System.out.println("Remaining Credit: UGX " + meter.getCreditBalance());
        System.out.println("Valve Open: " + meter.isValveOpen());

        // Load a new token
        double newBalance = meter.loadToken(500.0);

        System.out.println("\nAfter loading a token:");
        System.out.println("New Balance: UGX " + newBalance);
        System.out.println("Valve Open: " + meter.isValveOpen());
    }
}