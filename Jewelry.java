public class Jewelry {
    //instance vars
    private String customer;
    private String material;
    private String gem;
    private int amountGem;

    //jewelry constructor
    public Jewelry (String customer, String material, String gem, int amountGem) {
        this.customer = customer;
        this.material = material;
        this.gem = gem;
        this.amountGem = amountGem;
    }

    //getters and setters
    public String getCustomer(){
        return customer;
    }//ends getCustomer

    public String getMaterial(){
        return material;
    }//ends getMaterial

    public String getGem(){
        return gem;
    }//ends getGem

    public int getAmountGem(){
        return amountGem;
    }//ends getAmountGem

    private void setCustomer(String customer) {
        this.customer = customer;
    }//ends setCustomer

    private void setMaterial(String material) {
        this.material = material;
    }//ends setMaterial

    private void setGem(String gem) {
        this.gem = gem;
    }//ends setGem

    private void setAmountGem(int amountGem) {
        this.amountGem = amountGem;
    }//ends setAmountGem

    //display method
    public void displayDetails() {
        System.out.println("Customer name: " + customer);
        System.out.println("Material: " + material);
        System.out.println("Gem type: " + gem);
        System.out.println("Amount of gems: " + amountGem);
    }
}
