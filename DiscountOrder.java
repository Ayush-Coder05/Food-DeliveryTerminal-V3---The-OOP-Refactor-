class DiscountedOrder extends Order {
    private float discountPercent;

    public DiscountedOrder(FoodItem item, int quantity, float discountPercent) {
        super(item, quantity);
        this.discountPercent = discountPercent;
    }

    @Override
    public float calculateTotal() {
        float total = item.getPrice() * quantity;
        return total - (total * discountPercent / 100);
    }
}