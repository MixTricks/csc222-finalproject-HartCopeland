import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int orders = 0; //how many orders there are for rings.
        ArrayList<Necklace> necklaces = new ArrayList<>();
        ArrayList<Watch> watches = new ArrayList<>();
        ArrayList<Ring> rings = new ArrayList<>();

        Scanner sc = new Scanner();

        System.out.println("\nEmerald City Jeweler");
        System.out.println("1. Add new order");
        System.out.println("2. Add new watch order");
        System.out.println("3. Add new ring order");
        System.out.println("4. Display all orders");
        System.out.println("5. Display certain order(s)");
        System.out.println("0. Exit");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();
    }
}