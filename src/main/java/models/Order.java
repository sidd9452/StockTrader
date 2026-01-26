
package models;

public class Order {

    public enum Type { BUY, SELL }

    private final String orderId;
    private final String stockSymbol;
    private final Type type;
    private final double price;
    private int quantity;
    private final long timestamp;

    public Order(String orderId, String stockSymbol, Type type,
                 double price, int quantity) {
        this.orderId = orderId;
        this.stockSymbol = stockSymbol;
        this.type = type;
        this.price = price;
        this.quantity = quantity;
        this.timestamp = System.currentTimeMillis();
    }

    public String getStockSymbol() { return stockSymbol; }
    public Type getType() { return type; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }
    public long getTimestamp() { return timestamp; }

    public void reduceQuantity(int qty) {
        this.quantity -= qty;
    }
}
