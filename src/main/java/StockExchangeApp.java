

import engine.MatchingEngine;
import orderbook.OrderBook;
import trader.Trader;

import java.util.concurrent.*;

public class StockExchangeApp {

    public static void main(String[] args) {

        BlockingQueue queue = new LinkedBlockingQueue();
        OrderBook book = new OrderBook();

        ExecutorService engine = Executors.newSingleThreadExecutor();
        engine.submit(new MatchingEngine(queue, book));

        ExecutorService traders = Executors.newFixedThreadPool(5);
        for (int i = 0; i < 5; i++) {
            traders.submit(new Trader(queue));
        }
    }
}
