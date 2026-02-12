import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
    public String getName() {
        return name;
    }
    public double getPrice() {
        return price;
    }
    @Override
    public String toString() {
        return name + " - " +price;
    }
}
public class ss10_6{
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", 12000));
        products.add(new Product("Mouse", 300));
        products.add(new Product("Keyboard", 800));

        Collections.sort(products, new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                return Double.compare(o1.getPrice(), o2.getPrice());
            }
        });
        System.out.println("Danh sách sắp xếp theo giá tăng dần: ");
        for(Product product : products) System.out.println(product);

        Collections.sort(products, (p1, p2) -> p1.getName().compareTo(p2.getName()));
        System.out.println("Danh sách sắp xếp theo tên tăng dần: ");
        for(Product product : products) System.out.println(product);
    }
}