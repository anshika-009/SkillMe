import java.util.ArrayList;
import java.util.List;

public class Inventory{
    List<Product> products = new ArrayList<>();

    public void addProduct(Product a){
        products.add(a);
    }

    public Product findById(String id){
        for(Product product: products){
            String currentId = product.id;
            if(currentId.equals(id)){
                return product;
            }
        }
        return null;
    }

    public void listProducts(){
        for(Product product: products){
            System.out.print(product.id+" ");
            System.out.print(product.name+" ");
            System.out.print(String.format("%.2f", product.price)+" ");
            System.out.println(product.stockQuantity);
        }
    }

    public void lowStockAlert(int threshold){
        boolean found = false;
        for(Product product: products){
            if(product.stockQuantity < threshold){
                System.out.println(product.id+" "+product.name+" "+product.stockQuantity);
                found = true;
            }
        }
        if(!found){
            System.out.println("no products are low on stock.");
        }
    }
}