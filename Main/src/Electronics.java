import java.time.LocalDateTime;

public class Electronics extends Product implements Returnable {
    private String brand;
    private int warrantyMonths;

    public Electronics(String id,String name,double price, int stock, String brand, int warrantyMonths){
        super(id, name, price, stock);
        this.brand = brand;
        this.warrantyMonths = warrantyMonths;
    }

    public String returnType(){
        return "Electronic";
    }

}
