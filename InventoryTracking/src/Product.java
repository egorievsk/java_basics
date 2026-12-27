public abstract class Product implements Discountable{
    protected String name;
    protected double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public void printInfo() {
        System.out.println(name + " - " + price + " rubles.");
    }

    @Override
    public void applyDiscount(double percent) {
        price = price - (price * percent / 100);
    }

    public abstract  double getTotalPrice();

}
