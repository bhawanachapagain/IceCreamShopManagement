package finalprojecttester;
/**
 * Represents a customer of the ice cream shop
 */
public class Customer {
    // Customer information
    private String customerID;  // Unique identifier
    private String name;       // Customer's name
    private String email;      // Contact email
    private String phone;      // Contact phone
    private int loyaltyPoints; // Rewards points

    /**
     * Creates a new customer
     * @param customerID unique ID
     * @param name full name
     * @param email contact email
     * @param phone contact phone
     */
    public Customer(String customerID, String name, String email, String phone) {
        this.customerID = customerID;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.loyaltyPoints = 0; // Start with 0 points
    }

    /**
     * Adds loyalty points to customer's account
     * @param points points to add (must be positive)
     */
    public void addLoyaltyPoints(int points) {
        if (points > 0) {
            loyaltyPoints += points;
        }
    }

    // Simple customer information display
    @Override
    public String toString() {
        return name + " - ID: " + customerID + " (" + loyaltyPoints + " points)";
    }

    // Getters (no setters to protect data integrity)
    public String getCustomerID() { return customerID; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public int getLoyaltyPoints() { return loyaltyPoints; }
}