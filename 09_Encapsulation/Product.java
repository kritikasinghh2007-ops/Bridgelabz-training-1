import java.util.Scanner;
abstract class Product {
    private int productId;
    private String name;
    private double price;
    public Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }
    public int getProductId() { return productId; }
    public void setProductId(int productId) { this.productId = productId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public abstract double calculateDiscount();
    public void displayDetails() {
        System.out.println("Product ID: " + productId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
    }
}
interface Taxable {
    double calculateTax();
    void getTaxDetails();
}
class Electronics extends Product implements Taxable {
    public Electronics(int productId, String name, double price) {
        super(productId, name, price);
    }
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.10;
    }
    @Override
    public double calculateTax() {
        return getPrice() * 0.18;
    }
    @Override
    public void getTaxDetails() {
        System.out.println("Tax: 18% GST applied.");
    }
}
class Clothing extends Product implements Taxable {
    public Clothing(int productId, String name, double price) {
        super(productId, name, price);
    }
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.20;
    }
    @Override
    public double calculateTax() {
        return getPrice() * 0.05;
    }
    @Override
    public void getTaxDetails() {
        System.out.println("Tax: 5% GST applied.");
    }
}
class Groceries extends Product {
    public Groceries(int productId, String name, double price) {
        super(productId, name, price);
    }
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.05;
    }
}
public class ECommercePlatform {
    public static void printFinalPrices(List<Product> products) {
        for (Product p : products) {
            p.displayDetails();
            double discount = p.calculateDiscount();
            double tax = 0;
            if (p instanceof Taxable) {
                tax = ((Taxable) p).calculateTax();
                ((Taxable) p).getTaxDetails();
            } else {
                System.out.println("No tax applied.");
            }
            double finalPrice = p.getPrice() + tax - discount;
            System.out.println("Discount: " + discount);
            System.out.println("Final Price: " + finalPrice);
            System.out.println("-------------------------");
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Product> products = new ArrayList<>();
        System.out.print("Enter number of products: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details for Product " + (i + 1));
            System.out.print("Enter Product ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Price: ");
            double price = sc.nextDouble();
            sc.nextLine();
            System.out.print("Enter Category (E=Electronics, C=Clothing, G=Groceries): ");
            char cat = sc.next().charAt(0);
            if (cat == 'E' || cat == 'e') {
                products.add(new Electronics(id, name, price));
            } else if (cat == 'C' || cat == 'c') {
                products.add(new Clothing(id, name, price));
            } else {
                products.add(new Groceries(id, name, price));
            }
        }
        System.out.println("\n--- Product Final Prices ---");
        printFinalPrices(products);
    }
}