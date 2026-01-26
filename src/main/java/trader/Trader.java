package trader;



import models.Order;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;

public class Trader implements Runnable {

    private final BlockingQueue<Order> queue;

    public Trader(BlockingQueue<Order> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        for (int i = 0; i < 20; i++) {
            try {
                Order.Type type = Math.random() > 0.5 ? Order.Type.BUY : Order.Type.SELL;
                Order order = new Order(
                        UUID.randomUUID().toString(),
                        "AAPL",
                        type,
                        100 + Math.random() * 10,
                        1 + (int) (Math.random() * 5)
                );
                queue.put(order);
                Thread.sleep(100);
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}
