import java.util.Scanner;
class Cart {
    String name;
    double price;
    int qty;
    CartItem(String name, double price, int qty) {
        this.name = name;
        this.price = price;
        this.qty = qty;
    }
    double getTotal() {
        return price * qty;
    }
}
class ShoppingCart {
    List<CartItem> items = new ArrayList<>();
    void addItem(String name, double price, int qty) {
        items.add(new CartItem(name, price, qty));
        System.out.println(qty + " x " + name + " added.");
    }
    void removeItem(String name) {
        items.removeIf(i -> i.name.equalsIgnoreCase(name));
        System.out.println(name + " removed.");
    }
    void showTotal() {
        double total = 0;
        for (CartItem i : items) {
            System.out.println(i.qty + " x " + i.name + " = " + i.getTotal());
            total += i.getTotal();
        }
        System.out.println("Total Cost: " + total);
    }
}
public class ShoppingCartDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();
        int choice;
        do {
            System.out.println("\n1.Add  2.Remove  3.Total  4.Exit");
            choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Item name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();
                    cart.addItem(name, price, qty);
                    break;
                case 2:
                    System.out.print("Item to remove: ");
                    String remove = sc.nextLine();
                    cart.removeItem(remove);
                    break;
                case 3:
                    cart.showTotal();
                    break;
            }
        } while (choice != 4);
    }
}