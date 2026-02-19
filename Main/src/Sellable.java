public interface Sellable {
    double getPrice();
    int getStock();
    void sell(int quantity) throws InsufficientStockException;
    void restock(int quantity);
}

