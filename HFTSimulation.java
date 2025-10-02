import java.util.*;
public class HFTSimulation {
    public static void main(String[] args) throws InterruptedException {
        OrderBook ob = new OrderBook();
        Random rand = new Random();
        int orderId = 1;

        // Run simulation for 20 random orders
        for (int i = 0; i < 20; i++) {
            String type = rand.nextBoolean() ? "buy" : "sell";
            double price = 100 + rand.nextInt(11); // Random price between 100-110
            int qty = 1 + rand.nextInt(100);        // Random quantity 1-10

            Order order = new Order(orderId++, type, price, qty);
            System.out.println("New Order: " + order);
            ob.addOrder(order);

            ob.showOrderBook();

            Thread.sleep(500); // wait 0.5 seconds before next order
        }
    }
}