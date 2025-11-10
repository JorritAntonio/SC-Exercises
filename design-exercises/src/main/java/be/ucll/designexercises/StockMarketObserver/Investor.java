package be.ucll.designexercises.StockMarketObserver;

public interface Investor {
    void update(String stockSymbol, double stockPrice);
}
