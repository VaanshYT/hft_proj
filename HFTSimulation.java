public class HFTSimulation {
    public static void main(String[] args) {
        OrderBook ob = new OrderBook();

        // One producer, 20 orders
        Thread producer = new Thread(new Producer(ob, 20, 1));

        // Consumer continuously prints order book
        Thread consumer = new Thread(new Consumer(ob));

        producer.start();
        consumer.start();
    }
}