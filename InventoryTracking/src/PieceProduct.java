public class PieceProduct extends Product{
    private int quantity;

    PieceProduct(String name, double price, int quantity) {
        super(name, price);
        this.quantity = quantity;
    }

    public double getTotalPrice(){
        return price * quantity;
    }

    @Override
    public void printInfo(){
        System.out.println(name + " - price for item:" + price + " rubles. Total summary: " + getTotalPrice() + " rubles.");
    }
}
