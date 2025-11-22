public class Watch extends Jewelry{
   //watch vars
    private boolean smart;
    private boolean glow; //as in if it glows in the dark
    private String strapMaterial;
    private double strapLength; //in inches

    //watch constructor
    public Watch(String customer, String material, String gem, int amountGem, boolean smart, boolean glow, String strapMaterial, double strapLength) {
        super(customer, material, gem, amountGem);
        this.smart = smart;
        this.glow = glow;
        this.strapMaterial = strapMaterial;
        this.strapLength = strapLength;
    }

    //getters and setters
    public boolean isSmart() {
        return smart;
    }//ends isSmart

    public boolean isGlow() {
        return glow;
    }//ends isGlow

    public String getStrapMaterial() {
        return strapMaterial;
    }//ends getStrapMaterial

    public double getStrapLength() {
        return strapLength;
    }//ends getStrapLength

    private void setSmart(boolean smart) {
        this.smart = smart;
    }//ends setSmart

    private void setGlow(boolean glow) {
        this.glow = glow;
    }//ends setGlow

    private void setStrapMaterial(String strapMaterial) {
        this.strapMaterial = strapMaterial;
    }//ends setStrapMaterial

    private void setStrapLength(double strapLength) {
        this.strapLength = strapLength;
    }//ends setStrapLength

    //display the watch objects
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.println("Smart watch?: " + smart);
        System.out.println("Glow in the dark?: " + glow);
        System.out.println("Strap material: " + strapMaterial);
        System.out.println("Strap length: " + strapLength  + " inches");
        System.out.println("-----------------------\n");
    }
}
