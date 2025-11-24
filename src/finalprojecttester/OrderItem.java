package finalprojecttester;
/**
 * Base class for all orderable items (cones, cups, sundaes)
 */
public abstract class OrderItem {
    private int quantity; // How many of this item is ordered

    /**
     * Creates an order item
     * @param quantity how many are ordered (minimum 1)
     */
    public OrderItem(int quantity) {
        setQuantity(quantity); // Use setter for validation
    }

    /**
     * Calculates the price of this item
     * @return price in dollars
     */
    public abstract double getPrice();

    /**
     * Sets the quantity, ensuring it's at least 1
     * @param quantity new quantity
     */
    public void setQuantity(int quantity) {
        if (quantity < 1) {
            this.quantity = 1;
        } else {
            this.quantity = quantity;
        }
    }

    public int getQuantity() { return quantity; }
}