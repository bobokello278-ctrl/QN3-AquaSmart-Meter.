public class SmartMeter {

    // ---------- Fields ----------
    private String meterId;
    private double creditBalance;
    private boolean valveOpen;

    // ---------- Constants ----------
    private static final double RATE_PER_LITRE = 50.0; // UGX per litre

    // ---------- Constructor ----------
    public SmartMeter(String meterId, double openingCreditBalance) {
        this.meterId = meterId;
        this.creditBalance = openingCreditBalance;
        this.valveOpen = true; // valve starts open
    }

    // ---------- Behaviour ----------

    public double loadToken(double amount) {
        creditBalance += amount;

        if (!valveOpen) {
            valveOpen = true;
        }

        return creditBalance;
    }

    public boolean recordConsumption(double litres) {
        if (!valveOpen) {
            return false;
        }

        double cost = litres * RATE_PER_LITRE;
        creditBalance -= cost;

        if (creditBalance <= 0) {
            creditBalance = 0;
            valveOpen = false;
        }

        return true;
    }

    // ---------- Getters ----------

    public String getMeterId() {
        return meterId;
    }

    public double getCreditBalance() {
        return creditBalance;
    }

    public boolean isValveOpen() {
        return valveOpen;
    }

    @Override
    public String toString() {
        return "SmartMeter{" +
                "meterId='" + meterId + '\'' +
                ", creditBalance=" + creditBalance +
                ", valveOpen=" + valveOpen +
                '}';
    }

    // ---------- Main method for quick testing ----------
    public static void main(String[] args) {
        SmartMeter meter = new SmartMeter("MTR-001", 200.0);

        System.out.println(meter); // balance=200, valve open

        meter.recordConsumption(3); // costs 150, balance -> 50
        System.out.println(meter);

        meter.recordConsumption(2); // costs 100, balance -> -50 -> clamped to 0, valve closes
        System.out.println(meter);

        boolean dispensed = meter.recordConsumption(1); // blocked, valve closed
        System.out.println("Dispensed? " + dispensed);

        meter.loadToken(500); // re-opens valve, balance -> 500
        System.out.println(meter);
    }
}
