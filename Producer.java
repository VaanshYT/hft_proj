import java.util.*;

class Producer implements Runnable {
    private OrderBook ob;
    private Random rand;
    private int maxOrders;
    private int startId;

    public Producer(OrderBook ob, int maxOrders, int startId) {
        this.ob = ob;
        this.rand = new Random();
        this.maxOrders = maxOrders;
        this.startId = startId;
    }

    @Override
    public void run() {
        for (int i = 0; i < maxOrders; i++) {
            String type = rand.nextBoolean() ? "buy" : "sell";
            double price = 100 + rand.nextInt(11); // Price 100-110
            int qty = 1 + rand.nextInt(10);        // Quantity 1-10

            Order order = new Order(startId + i, type, price, qty);
            System.out.println("New Order: " + order);
            ob.addOrder(order);

            try {
                Thread.sleep(200); // 0.2 seconds between orders
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}
