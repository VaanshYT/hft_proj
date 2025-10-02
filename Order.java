class Order {
    int id;
    String type; // "buy" or "sell"
    double price;
    int quantity;
    long timestamp;

    public Order(int id, String type, double price, int quantity) {
        this.id = id;
        this.type = type.toLowerCase();
        this.price = price;
        this.quantity = quantity;
        this.timestamp = System.currentTimeMillis();
    }

    @Override
    public String toString() {
        return type.toUpperCase() + "(id=" + id + ", price=" + price + ", qty=" + quantity + ")";
    }
}
