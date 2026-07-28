class SimpleOrder extends Order {
    public SimpleOrder(FoodItem item, int quantity) {
        super(item, quantity);
    }

    @Override
    public float calculateTotal() {
        return item.getPrice() * quantity;
    }
}