import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ArrayBlockingQueue;

public class Main {
    public static void main(String[] args) {
        BlockingQueue<Order> counter = new ArrayBlockingQueue<>(10);
        Thread kitchen = new Thread(new Kitchen(counter));
        Thread waiter1 = new Thread(new Waiter("Ivan", counter));
        Thread waiter2 = new Thread(new Waiter("Anna", counter));

        waiter1.start();
        waiter2.start();
        kitchen.start();
    }
}