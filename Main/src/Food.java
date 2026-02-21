import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class Food extends Product implements Perishable{
    private LocalDate expirydate;
    private String category;

    public Food(String id, String name, double price, int stock, LocalDate expirydate,String category) {
        super(id, name, price, stock);
        this.expirydate = expirydate;
        this.category = category;
    }

    public LocalDate getExpiryDate(){
        return expirydate;
    }

    @Override
    public String returnType(){
        return "Food";
    }

}
