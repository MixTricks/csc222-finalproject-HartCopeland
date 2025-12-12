import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final String REPORTS_DIR = "src/data/reports"; //for storing data
    public static void main(String[] args) {
        int necklaceOrders = 0; //how many orders there are for necklaces.
        int watchOrders = 0; //How many orders there are for watches.
        int ringOrders = 0; //how many orders there are for rings
        int totalOrders = 0; //total orders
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
            System.out.println("6. Download existing data");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();


            switch (choice) {
                case 1:
                    //adds a new necklace order
                    System.out.print("Enter customer name (First and last): ");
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
                    necklaceOrders = necklaceOrders + 1;
                    totalOrders = totalOrders + 1;
                    System.out.println("Added new necklace!\n");
                    break;
                case 2:
                    //adds a new watch order
                    System.out.print("Enter customer name (First and last): ");
                    customer = sc.nextLine();
                    System.out.print("Enter the metal material: ");
                    material = sc.nextLine();
                    System.out.print("Enter the gemstone: ");
                    gem = sc.nextLine();
                    System.out.print("Enter the amount of gems: ");
                    amountGem = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Is it a smart watch?: ");
                    boolean smart = sc.nextBoolean();
                    System.out.print("Does it glow in the dark?: ");
                    boolean glow = sc.nextBoolean();
                    sc.nextLine();
                    System.out.print("Enter strap material: ");
                    String strapMaterial = sc.nextLine();
                    System.out.print("Enter the length of the strap: ");
                    double strapLength = sc.nextDouble();
                    sc.nextLine();
                    Watch brand_watch = new Watch(customer, material, gem, amountGem, smart, glow, strapMaterial, strapLength);
                    watches.add(brand_watch);
                    watchOrders = watchOrders + 1;
                    totalOrders = totalOrders + 1;
                    System.out.println("Added new watch!\n");
                    break;
                case 3:
                    //adds a new ring order
                    System.out.print("Enter customer name (First and last): ");
                    customer = sc.nextLine();
                    System.out.print("Enter the metal material: ");
                    material = sc.nextLine();
                    System.out.print("Enter the gemstone: ");
                    gem = sc.nextLine();
                    System.out.print("Enter the amount of gems: ");
                    amountGem = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter the diameter of the ring: ");
                    double diameter = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Is it a wedding ring?: ");
                    boolean wedding = sc.nextBoolean();
                    System.out.print("How many rings?: ");
                    int ringAmount = sc.nextInt();
                    sc.nextLine();
                    Ring brand_ring = new Ring(customer, material, gem, amountGem, diameter, wedding, ringAmount);
                    rings.add(brand_ring);
                    ringOrders = ringOrders + 1;
                    totalOrders = totalOrders + 1;
                    System.out.println("Added new ring!\n");
                    break;
                case 4:
                    //displays everything
                    int i = 0;
                    while (i < totalOrders){
                        if (necklaceOrders > i) {
                            necklaces.get(i).displayDetails();
                        }
                        if (watchOrders > i) {
                            watches.get(i).displayDetails();
                        }
                        if (ringOrders > i) {
                            rings.get(i).displayDetails();
                        }
                        i = i +1;
                    }
                    break;
                case 5:
                    System.out.print("Which customer order would you like to see? (First and Last Name): ");
                    String searchJewelry = sc.nextLine();
                    boolean found = false;
                    for (Necklace necklace : necklaces) {
                        if (necklace.getCustomer().equalsIgnoreCase(searchJewelry)) {
                            found = true;
                            necklace.displayDetails();
                            break;
                        }
                    }
                    for (Watch watch : watches) {
                        if (watch.getCustomer().equalsIgnoreCase(searchJewelry)) {
                            found = true;
                            watch.displayDetails();
                            break;
                        }
                    }
                    for (Ring ring : rings) {
                        if (ring.getCustomer().equalsIgnoreCase(searchJewelry)) {
                            found = true;
                            ring.displayDetails();
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Sorry, no address found with that name.");
                    }
                    break;
                case 6:
                    if (necklaces.isEmpty() && watches.isEmpty() && rings.isEmpty()) {
                        System.out.println("No data loaded."); //incase there is nothing in all of them. One must have something
                        break;
                    }
                    String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
                    Path outPath = Paths.get(REPORTS_DIR, "all_orders_report.txt");
                    //main export method

                    try (PrintWriter out = new PrintWriter(Files.newBufferedWriter(outPath))) {
                        out.printf("All Orders Report  (%s)%n", ts);
                        out.println("----------------------------------------------------------------------------------------------------------------------------------------");
                        i = 0;
                        while (i < totalOrders){
                            if (necklaceOrders > i) {
                                out.printf("%-30.30s %-10.10s %-10.10s %-22.22s %-10.10s %-10.10s %-10.10s%n",
                                        "Customer","Material","Gem","Amount of Gems","Length","Locket","Chain");
                                for (Necklace n : necklaces) {
                                    out.printf("%-30.30s %-10.10s %-10.10s %-22.22s %-10.10s %-10.10s %-10.10s%n",
                                            n.getCustomer(),n.getMaterial(),n.getGem(),n.getAmountGem(),n.getLength(),n.isLocket(),n.isChain());
                                    necklaceOrders = 0;
                                }
                                out.println("----------------------------------------------------------------------------------------------------------------------------------------");
                            }
                            if (watchOrders > i) {
                                out.printf("%-30.30s %-10.10s %-10.10s %-22.22s %-10.10s %-10.10s %-22.22s %-22.22s%n",
                                        "Customer","Material","Gem","Amount of Gems","Smart","Glow","Strap Material","Strap Length");
                                for (Watch w: watches) {
                                    out.printf("%-30.30s %-10.10s %-10.10s %-22.22s %-10.10s %-10.10s %-22.22s %-22.22s%n",
                                            w.getCustomer(),w.getMaterial(),w.getGem(),w.getAmountGem(),w.isSmart(),w.isGlow(),w.getStrapMaterial(),w.getStrapLength());
                                    watchOrders = 0;
                                }
                                out.println("----------------------------------------------------------------------------------------------------------------------------------------");
                            }
                            if (ringOrders > i) {
                                out.printf("%-30.30s %-10.10s %-10.10s %-22.22s %-10.10s %-10.10s %-22.22s%n",
                                        "Customer","Material","Gem","Amount of Gems","Diameter","Wedding","Amount of Rings");
                                for (Ring r: rings) {
                                    out.printf("%-30.30s %-10.10s %-10.10s %-22.22s %-10.10s %-10.10s %-22.22s%n",
                                            r.getCustomer(),r.getMaterial(),r.getGem(),r.getAmountGem(),r.getDiameter(),r.isWedding(),r.getRingAmount());
                                    ringOrders = 0;
                                }
                                out.println("----------------------------------------------------------------------------------------------------------------------------------------");
                            }
                            i = i +1;
                        }
                        out.println("Total orders: " + totalOrders);
                        System.out.println("Saved report: " + outPath.toString());
                    } catch (IOException e) {
                        //catching any errors when making it.
                        System.out.println("Error writing " + outPath + ": " + e.getMessage());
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