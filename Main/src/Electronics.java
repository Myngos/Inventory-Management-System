public class Electronics extends Product implements Sellable,Returnable {
    private String brand;
    private int warrantyMonths;

    // Specific implementation

    public Electronics(String id,String name,double price, int stock, String brand, int warrantyMonths){
        super(id, name, price, stock);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    @Override
    public double getPrice() {
        return price ;
    }

    @Override
    public int getStock() {
        return stock;
    }

    @Override
    public void sell(int quantity) throws InsufficientStockException {

    }
    @Override
    public void restock(int quantity) {

    }

    public String returnType(){
        return "Electronic";
    }

}
