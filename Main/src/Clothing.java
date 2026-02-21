public class Clothing extends Product implements Returnable {

    private int size;
    private String material;
    public Clothing(String id, String name, double price, int stock, int size,String material) {
        super(id, name, price, stock);
        this.size = size;
        this.material = material;
    }

    public String returnType(){
        return "Clothing";
    }
}
