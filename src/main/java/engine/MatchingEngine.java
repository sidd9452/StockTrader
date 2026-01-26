package engine;



import models.*;
import orderbook.OrderBook;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;

public class MatchingEngine implements Runnable {

    private final BlockingQueue<Order> queue;
    private final OrderBook book;

    public MatchingEngine(BlockingQueue<Order> queue, OrderBook book) {
        this.queue = queue;
        this.book = book;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Order order = queue.take();
                book.addOrder(order);
                match(order.getStockSymbol());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    private void match(String symbol) {
        while (true) {
            Order buy = book.peekBestBuy(symbol);
            Order sell = book.peekBestSell(symbol);

            if (buy == null || sell == null || buy.getPrice() < sell.getPrice())
                return;

            int qty = Math.min(buy.getQuantity(), sell.getQuantity());

            Trade trade = new Trade(UUID.randomUUID().toString(),
                    symbol, sell.getPrice(), qty);
            System.out.println(trade);

            buy.reduceQuantity(qty);
            sell.reduceQuantity(qty);

            if (buy.getQuantity() == 0) book.removeBestBuy(symbol);
            if (sell.getQuantity() == 0) book.removeBestSell(symbol);
        }
    }
}
