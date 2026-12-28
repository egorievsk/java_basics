public abstract class Product {
    protected String name;
    protected double basePrice;
    protected static int countProduct = getCountProduct(); // считает в общем сколько продуктов, но не каждый в отдельности

    Product(String name, double priceCurrent){
        this.name = name;
        this.basePrice = priceCurrent;
    }

    private static int getCountProduct(){
        return countProduct++;
    }

    public void printInfo() {
        System.out.println("Item" + "'" + name + "'" + " total amount: " + getFinalPrice() + " rubles.");
    }

    public abstract double getFinalPrice();
}
