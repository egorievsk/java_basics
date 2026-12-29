import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;

public class Order {
    private static int counter;
    private final int id = getIdOrder();
    LocalDate dateOrder;
    private OrderStatus orderStatus;
    private ArrayList<Product> items = new ArrayList<>();
    public static HashMap<String, Integer> statistic = new HashMap<>();

    Order(String dateStr) {
        counter++;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        try {
            dateOrder = LocalDate.parse(dateStr, formatter);
        } catch (DateTimeException e) {
            System.out.println("Неверный формат даты.");
            dateOrder = LocalDate.now();
        }
        orderStatus = OrderStatus.NEW;
    }

    private int getIdOrder() {
        return (int) (Math.random() * 1000);
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void addItem(Product product){
        items.add(product);
        int currentCountTheProduct = statistic.getOrDefault(product.name,0);
        statistic.put(product.name, currentCountTheProduct  + 1);
    }

    public void pay(){
        switch (orderStatus) {
            case OrderStatus.CANCELLED -> System.out.println("Отмененный заказ нельзя оплатить!");
            default -> orderStatus = OrderStatus.PAID;
        }
    }

    public double getTotalAmount() {
        return items.stream().mapToDouble(Product::getFinalPrice).sum();
    }

    public void printReceipt(){
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        System.out.println("Номер заказа: " + id + " " + dateOrder.format(formatter)
                + ", " + orderStatus.getTitle() + "\n");
        items.stream().forEach(product -> product.printInfo());

        System.out.println(getTotalAmount());
    }

    public String getListProducts() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        String textReceipt = "Номер заказа: " + id + " " + dateOrder.format(formatter)
                + ", " + orderStatus.getTitle() + "\n";
        for (Product p : items) {
            textReceipt = textReceipt + (textReceipt.isEmpty() ? "" : "\n") + "Item: " + "'" + p.name + "'" + " total amount: " + p.getFinalPrice() + " rubles.";
        }

        return textReceipt;
    }
}
