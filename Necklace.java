public class Necklace extends Jewelry{
    //necklace vars
    private double length; //in inches
    private boolean locket;
    private boolean chain;

    //necklace constructor
    public Necklace(String customer, String material, String gem, int amountGem, double length, boolean locket, boolean chain) {
        super(customer, material, gem, amountGem);
        this.length = length;
        this.locket = locket;
        this.chain = chain;
    }

    //setters and getters for necklace

    public double getLength() {
        return length;
    }//ends getLength

    public boolean isLocket() {
        return locket;
    }//ends isLocket

    public boolean isChain() {
        return chain;
    }//ends isChain

    private void setLength(double length) {
        this.length = length;
    }//ends setLength

    private void setLocket(boolean locket) {
        this.locket = locket;
    }//ends setLocket

    private void setChain(boolean chain) {
        this.chain = chain;
    }//ends setChain

    //display the necklace objects
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Length of necklace: " + length + " inches");
        System.out.println("Locket?: " + locket);
        System.out.println("Chain?: " + chain);
        System.out.println("-----------------------\n");
    }
}
