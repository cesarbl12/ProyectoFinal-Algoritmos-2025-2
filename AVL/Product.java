package AVL;
public class Product {
    private final int id;
    private final String name;
    private final int stock;
    private final String location;

    public Product(int id, String name, int stock, String location) {
        this.id = id;
        this.name = name;
        this.stock = stock;
        this.location = location;
    }

    public int getId(){
        return id; 
    }
    public String getName(){
        return name; 
    }
    public int getStock(){ 
        return stock; 
    }
    public String getLocation(){ 
        return location; 
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", stock=" + stock +
                ", location='" + location + '\'' +
                '}';
    }
}
