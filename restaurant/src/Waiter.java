import java.util.concurrent.BlockingQueue;

public class Waiter implements Runnable {
    private String name;
    private BlockingQueue<Order> readyOrders;
    public Waiter(String name, BlockingQueue<Order> readyOrders) {
        this.name = name;
        this.readyOrders = readyOrders;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Order order = readyOrders.take();
                System.out.println("[Waiter " + name + "] took " + order);

                Thread.sleep(2000);
                System.out.println("[Waiter " + name + "] served " + order.getDish() + " on table " + order.getTable());
            }
        } catch (InterruptedException e) {
            System.out.println("[Waiter " + name + "] finished shift.");
        }
    }
}