import java.util.concurrent.BlockingQueue;

public class Kitchen implements Runnable {
    private BlockingQueue<Order> readyOrders;
    public Kitchen(BlockingQueue<Order> readyOrders) {
        this.readyOrders = readyOrders;
    }
    @Override
    public void run() {
        try {
            String[] menu = {"Pizza", "Pasta", "Kartofi", "Kalmari", "Skaridi"};
            for (int i = 1; i <= 10; i++) {
                String food = menu[(int) (Math.random() * menu.length)];
                Order newOrder = new Order(food, (int) (Math.random() * 10) + 1);

                System.out.println("[Kitchen] is cookimg: " + newOrder);
                Thread.sleep(1500);
                readyOrders.put(newOrder);
                System.out.println("[Kitchen] ready and given: " + newOrder);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}