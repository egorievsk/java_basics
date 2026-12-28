public class PieceProduct extends Product{
    private int quantity;

    PieceProduct(String nameProduct, double basePrice, int quantity) {
        super(nameProduct, basePrice);
        this.quantity = quantity;
    }

    @Override
    public void printInfo() {
        System.out.println("Item: '" + this.name + "'" + " with quintity: " + this.quantity + ", total amount: " + getFinalPrice() + " rubles.");
    }

    public double getFinalPrice() {
        return this.basePrice * this.quantity;
    }

}
