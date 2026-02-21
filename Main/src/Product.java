public abstract class Product implements Sellable {
    protected String id;
    protected String name;
    protected double price;
    protected int stock;

    // Common methods

    public Product(String id,String name,double price, int stock){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stock = stock;
    }
    @Override
    public double getPrice(){
        return price;
    };

    public int getStock(){
        return stock;
    };

    @Override
    public void sell(int quantity) throws InsufficientStockException {
        if(quantity < stock && quantity > 0){
            stock = stock - quantity;
        }else {
            throw new InsufficientStockException("Not enough"+ name+"in stock");
        }
    }

    @Override
    public void restock(int quantity) {

        if(quantity > 0){
            stock = stock + quantity;
        }else{
            System.out.println("Not enough!");
        }
    }
    public String getName(){
        return name;
    }

    public abstract String returnType();
}