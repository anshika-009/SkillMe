import java.util.Scanner;

public class Main{
    static Scanner sc = new Scanner(System.in);
    static Inventory inventory = new Inventory();
    public static void main(String[] args) {
        while(true){
            System.out.println("Choose among the following options:");
            System.out.println("1) Add product 2) List products 3) Increase stock 4) Decrease stock 5) Exit 6) Low stock alert");
            int option = sc.nextInt();
            sc.nextLine();
            switch(option){
                case 1: addProducts();break;
                case 2: inventory.listProducts();break;
                case 3: increaseStockForProduct();break;
                case 4: decreaseStockForProduct();break;
                case 5: System.out.println("exiting program!");return;
                case 6:
                    System.out.println("enter the threshold: ");
                    int threshold = sc.nextInt();
                    sc.nextLine();
                    inventory.lowStockAlert(threshold);
                    break;
                default: System.out.println("invalid option!");
            }
        }
    }

    public static void addProducts(){
        System.out.println("enter the number of products you need to add:");
        int number = sc.nextInt();
        sc.nextLine();
        for(int i = 0 ; i < number ; i ++){
            int productNumber = i+1;
            System.out.println("Product "+productNumber+": ");
            System.out.println("enter the id: ");
            String id = sc.nextLine();
            System.out.println("enter the name: ");
            String name = sc.nextLine();
            System.out.println("enter the price: ");
            float price = sc.nextFloat();
            sc.nextLine();
            System.out.println("enter the stock quantity: ");
            int stockQuantity = sc.nextInt();
            sc.nextLine();

            if(inventory.findById(id) != null){
                System.out.println("not added: a product with this id already exists.");
                continue;
            }
            if(price < 0 || stockQuantity < 0){
                System.out.println("not added: price and quantity can't be negative.");
                continue;
            }
            
            Product product = new Product(id, name, price, stockQuantity);
            inventory.addProduct(product);
            System.out.println("product added.");
        }
    }
    
    public static void increaseStockForProduct(){
        System.out.println("enter the product id: ");
        String id = sc.nextLine();
        Product a = inventory.findById(id);
        if(a == null){
            System.out.println("product with this id does not exist.");
            return;
        }
        System.out.println("enter the increment: ");
        int qty = sc.nextInt();
        if(qty <= 0){
            System.out.println("the quantity must be positive.");
            return;
        }
        a.increaseStock(qty);
    }

    public static void decreaseStockForProduct(){
        System.out.println("enter the product id: ");
        String id = sc.nextLine();
        Product a = inventory.findById(id);
        if(a == null){
            System.out.println("product with this id does not exist.");
            return;
        }
        System.out.println("enter the decrement: ");
        int qty = sc.nextInt();
        if(qty <= 0){
            System.out.println("the quantity must be positive.");
            return;
        }
        a.decreaseStock(qty);
    }
}