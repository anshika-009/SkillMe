public class Product{
    String id;
    String name;
    float price;
    int stockQuantity;

    public Product(String id, String name, float price, int stockQuantity){
        this.id = id;
        this.name = name;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    public void increaseStock(int amount){
        if(amount <= 0){
            System.out.println("the quantity must be positive.");
            return;
        }
        this.stockQuantity += amount;    
        System.out.println("stock quantity for product id "+this.id+" incremented");
    }

    public void decreaseStock(int amount){
        if(amount <= 0){
            System.out.println("the quantity must be positive.");
            return;
        }
        int currentQuantity = this.stockQuantity;
        if(currentQuantity - amount >= 0){
            this.stockQuantity -= amount;
            System.out.println("stock quantity for product id "+this.id+" decremented");
        }      
        else{
            System.out.println("can't remove more than the current stock.");
        }  
    }

}