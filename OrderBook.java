import java.util.*;

class OrderBook {
    // Max-heap for buy orders
    PriorityQueue<Order> buyOrders = new PriorityQueue<>((o1, o2) -> {
        if (o2.price != o1.price) return Double.compare(o2.price, o1.price);
        else return Long.compare(o1.timestamp, o2.timestamp);
    });

    // Min-heap for sell orders
    PriorityQueue<Order> sellOrders = new PriorityQueue<>((o1, o2) -> {
        if (o1.price != o2.price) return Double.compare(o1.price, o2.price);
        else return Long.compare(o1.timestamp, o2.timestamp);
    });

    List<String> tradeLog = new ArrayList<>();

    public void addOrder(Order order) {
        if (order.type.equals("buy")) buyOrders.add(order);
        else sellOrders.add(order);
        matchOrders();
    }

    private void matchOrders() {
        while (!buyOrders.isEmpty() && !sellOrders.isEmpty()) {
            Order buy = buyOrders.peek();
            Order sell = sellOrders.peek();

            if (buy.price >= sell.price) {
                int tradeQty = Math.min(buy.quantity, sell.quantity);
                double tradePrice = sell.price;
                tradeLog.add("Trade: BuyID=" + buy.id + ", SellID=" + sell.id +
                             ", Price=" + tradePrice + ", Qty=" + tradeQty);

                buy.quantity -= tradeQty;
                sell.quantity -= tradeQty;

                if (buy.quantity == 0) buyOrders.poll();
                if (sell.quantity == 0) sellOrders.poll();
            } else break;
        }
    }

    public void showOrderBook() {
        System.out.println("\nBUY Orders: " + buyOrders);
        System.out.println("SELL Orders: " + sellOrders);
        System.out.println("Trade Log: " + tradeLog);
    }
}
