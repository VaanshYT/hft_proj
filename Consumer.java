class Consumer implements Runnable {
    private OrderBook ob;

    public Consumer(OrderBook ob) {
        this.ob = ob;
    }

    @Override
    public void run() {
        while (true) {
            ob.showOrderBook();
            try {
                Thread.sleep(1000); // Show order book every 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}