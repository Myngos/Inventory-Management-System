import java.util.Date;

public class Food extends Product implements Sellable,Perishable{
    private Date expirydate;
    private String category;

    public Food(String id, String name, double price, int stock, Date expirydate,String category) {
        super(id, name, price, stock);
        this.expirydate = expirydate;
        this.category = category;
    }

    @Override
    public void sell(int quantity) throws InsufficientStockException {

    }
}
