import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int orders = 0; //how many orders there are for rings.
        ArrayList<Necklace> necklaces = new ArrayList<>();
        ArrayList<Watch> watches = new ArrayList<>();
        ArrayList<Ring> rings = new ArrayList<>();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\nEmerald City Jeweler");
            System.out.println("1. Add new necklace order");
            System.out.println("2. Add new watch order");
            System.out.println("3. Add new ring order");
            System.out.println("4. Display all orders");
            System.out.println("5. Display certain order(s)");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();


            switch (choice) {
                case 1:
                    //adds a new necklace order
                    System.out.print("Enter customer name: ");
                    String customer = sc.nextLine();
                    System.out.print("Enter the metal material: ");
                    String material = sc.nextLine();
                    System.out.print("Enter the gemstone: ");
                    String gem = sc.nextLine();
                    System.out.print("Enter the amount of gems: ");
                    int amountGem = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter the length of the necklace: ");
                    double length = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Is it a locket?: ");
                    boolean locket = sc.nextBoolean();
                    System.out.print("Is it a chain?: ");
                    boolean chain = sc.nextBoolean();
                    Necklace brand_necklace = new Necklace(customer, material, gem, amountGem, length, locket, chain);
                    necklaces.add(brand_necklace);
                    orders = orders + 1;
                    System.out.println("Added new necklace!\n");
                    break;
                case 2:
                    int i = 0;
                    while (i < orders) {
                        necklaces.get(i).displayDetails();
                        i = i + 1;
                    }
                    break;

                case 0:
                    //exits the program
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");

            }
        }
    }
}