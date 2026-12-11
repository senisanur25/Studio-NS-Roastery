public abstract class MenuItem implements Orderable {
    private String name;
    private double basePrice;

    public MenuItem(String name, double basePrice){
        this.name = name;
        this.basePrice = basePrice;
    }
    public String getName(){
        return this.name;
    }
    public void setName(String name){
        this.name = name;
    }
    public double getBasePrice(){
        return this.basePrice;
    }
    public void setBasePrice(double basePrice){
        this.basePrice = basePrice;
    }
    public abstract double calculatePrice();

    @Override
    public String toString(){
        return name + "-" + calculatePrice() + "TL";
    }
}