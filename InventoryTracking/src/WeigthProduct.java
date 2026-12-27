public class WeigthProduct extends Product{
    private double weight;

    WeigthProduct(String name,double price, double weigth){
        super(name, price);
        this.weight = weigth;
    }

    @Override
    public void printInfo() {
        System.out.println(name + " - " + "price for kg: "
                + price + " rubles, with total summary: " + price * weight + " rubles.") ;
    }

    public double getTotalPrice(){
        return price * weight;
    }
}
