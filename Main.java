public class Main {
    public static void main(String[] args) {
        Ring r = new Ring("James", "gold", "ruby", 1, 4.5, false, 1);

        Necklace n = new Necklace("Hope", "silver", "emerald", 2, 7, false, false);

        Watch w = new Watch("Peter", "silver", "diamond", 10, false, false, "leather", 6);

        r.displayDetails();
        n.displayDetails();
        w.displayDetails();
    }
}