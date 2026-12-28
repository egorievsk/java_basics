public class WeigthProduct extends Product {
    private double weight;

    WeigthProduct(String name, double price, double weightCurrent){
        super(name,price);
        this.weight = weightCurrent;
    }

    public double getFinalPrice() {
        return this.basePrice * this.weight;
    }

    @Override
    public void printInfo() {
        System.out.println("Item: '" + this.name + "'" + " weight: " + this.weight + ", total amount: " + getFinalPrice() + " rubles.");
    }


}
