abstract class Order {
    protected FoodItem item;
    protected int quantity;

    public Order(FoodItem item, int quantity) {
        this.item = item;
        this.quantity = quantity;
    }

    // Abstract method → must be implemented by subclasses
    public abstract float calculateTotal();

    @Override
    public String toString() {
        return quantity + " x " + item.getName() + " = ₹" + calculateTotal();
    }
}