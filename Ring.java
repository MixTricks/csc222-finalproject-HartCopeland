public class Ring extends Jewelry {
    //ring vars
    private double diameter; //in inches
    private boolean wedding;
    private int ringAmount; //for how many rings to be exact. ie 2 or 5

    //ring constructor
    public Ring(String customer, String material, String gem, int amountGem, double diameter, boolean wedding, int ringAmount) {
        super(customer, material, gem, amountGem);
        this.diameter = diameter;
        this.wedding = wedding;
        this.ringAmount = ringAmount;
    }

    //setters and getters for the ring
    public double getDiameter() {
        return diameter;
    }//ends GetDiameter

    public boolean isWedding() {
        return wedding;
    }//ends isWedding

    public int getRingAmount() {
        return ringAmount;
    }//ends ringAmount

    private void setDiameter(double diameter) {
        this.diameter = diameter;
    }//ends setDiameter

    private void setWedding(boolean wedding){
        this.wedding = wedding;
    }//ends setWedding

    private void setRingAmount(int ringAmount) {
        this.ringAmount = ringAmount;
    }//ends setRingAmount

    //display the ring objects
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Diameter of ring: " + diameter + " inches");
        System.out.println("Wedding?: " + wedding);
        System.out.println("Amount of rings: " + ringAmount);
        System.out.println("-----------------------\n");
    }
}
