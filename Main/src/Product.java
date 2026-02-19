import java.util.ArrayList;
import java.util.Scanner;

// Product.java (abstract class)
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
    public void sell(ArrayList<Product> products, Scanner sc) throws InsufficientStockException{
       System.out.println("1. Electronics ");
       System.out.println("2. Food");
       System.out.println("3. Clothing");
       System.out.println("What would you like to buy? :");
       int choice = sc.nextInt();
       sc.nextLine();

       if(choice == 1){
           for (int i = 0;i < products.size(); i++){

           }
       }
    };
    public void restock(int quantity){

    };
}