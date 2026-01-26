package orderbook;


import models.Order;
import java.util.*;
import java.util.concurrent.locks.*;

public class OrderBook {

    private final Map<String, PriorityQueue<Order>> buyOrders = new HashMap<>();
    private final Map<String, PriorityQueue<Order>> sellOrders = new HashMap<>();
    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    public void addOrder(Order order) {
        lock.writeLock().lock();
        try {
            Map<String, PriorityQueue<Order>> book =
                    order.getType() == Order.Type.BUY ? buyOrders : sellOrders;

            book.putIfAbsent(order.getStockSymbol(),
                    new PriorityQueue<>(order.getType() == Order.Type.BUY
                            ? Comparator.comparingDouble(Order::getPrice)
                            .reversed().thenComparingLong(Order::getTimestamp)
                            : Comparator.comparingDouble(Order::getPrice)
                            .thenComparingLong(Order::getTimestamp)));

            book.get(order.getStockSymbol()).add(order);
        } finally {
            lock.writeLock().unlock();
        }
    }

    public Order peekBestBuy(String symbol) {
        lock.readLock().lock();
        try {
            return buyOrders.getOrDefault(symbol, new PriorityQueue<>()).peek();
        } finally {
            lock.readLock().unlock();
        }
    }

    public Order peekBestSell(String symbol) {
        lock.readLock().lock();
        try {
            return sellOrders.getOrDefault(symbol, new PriorityQueue<>()).peek();
        } finally {
            lock.readLock().unlock();
        }
    }

    public void removeBestBuy(String symbol) {
        lock.writeLock().lock();
        try {
            buyOrders.get(symbol).poll();
        } finally {
            lock.writeLock().unlock();
        }
    }

    public void removeBestSell(String symbol) {
        lock.writeLock().lock();
        try {
            sellOrders.get(symbol).poll();
        } finally {
            lock.writeLock().unlock();
        }
    }
}

