public abstract class ShipmentOrder implements SummaryPrintable {

    protected String orderNumber;
    protected String customerName;
    protected double distanceKm;
    protected double baseFee;
    protected boolean insured;
    protected double lastCalculatedPrice;

    public ShipmentOrder(String orderNumber, String customerName, double distanceKm,
                         double baseFee, boolean insured) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.distanceKm = distanceKm;
        this.baseFee = baseFee;
        this.insured = insured;
    }

    // Getters
    public String getOrderNumber() {
        return orderNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public boolean isInsured() {
        return insured;
    }

    public double getLastCalculatedPrice() {
        return lastCalculatedPrice;
    }

    // Template Method - final so subclasses cannot change processing order
    public final void processOrder() {
        validateOrder();
        validateSpecificRules();

        double price = calculateBasePrice();
        price += calculateAdditionalFee();
        price = applyInsurance(price);
        price = applyBusinessDiscount(price);

        lastCalculatedPrice = price;
        printProcessingResult();
    }

    // Common validation - checks empty order number or non-positive distance
    private void validateOrder() {
        if (orderNumber == null || orderNumber.isEmpty()) {
            throw new IllegalArgumentException("Order number cannot be empty");
        }
        if (distanceKm <= 0) {
            throw new IllegalArgumentException("Distance must be positive");
        }
    }

    // Hook method - empty default implementation
    protected void validateSpecificRules() {
        // Default: no specific rules
    }

    // Adds 7% to price if insured
    private double applyInsurance(double price) {
        if (insured) {
            return price * 1.07;
        }
        return price;
    }

    // Hook method - by default returns the same price
    protected double applyBusinessDiscount(double price) {
        return price;
    }

    // Prints information after processing
    private void printProcessingResult() {
        System.out.println("Processed order " + orderNumber + " (" + getShipmentType()
                + ") - final price: " + String.format("%.2f", lastCalculatedPrice) + " PLN");
    }

    // Returns a readable summary line
    public String buildSummaryLine() {
        return "Order: " + orderNumber + " | Customer: " + customerName
                + " | Type: " + getShipmentType()
                + " | Last price: " + String.format("%.2f", lastCalculatedPrice) + " PLN";
    }

    // Abstract methods - implemented by subclasses
    protected abstract double calculateBasePrice();

    protected abstract double calculateAdditionalFee();

    public abstract String getShipmentType();
}
