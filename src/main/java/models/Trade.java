package models;


public class Trade {

    private final String tradeId;
    private final String stockSymbol;
    private final double price;
    private final int quantity;

    public Trade(String tradeId, String stockSymbol,
                 double price, int quantity) {
        this.tradeId = tradeId;
        this.stockSymbol = stockSymbol;
        this.price = price;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "TRADE | " + stockSymbol +
                " | Qty=" + quantity +
                " | Price=" + price;
    }
}
