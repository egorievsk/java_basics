import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Order order1 = new Order("28.12.2026");
        order1.addItem(new WeigthProduct("Beef", 987,2.456D));
        order1.addItem(new PieceProduct("Butter oil 200 gr.",195,1));
        order1.addItem(new PieceProduct("Soda Pop 1L", 170,1));
        order1.addItem(new PieceProduct("bread white", 61,2));
        order1.pay();

        Order order2 = new Order("27.12.2026");
        order2.addItem(new PieceProduct("Coca-Cola 2L",290,2));
        order2.addItem(new PieceProduct("Butter oil 400 gr.",469,1));
        order2.addItem(new PieceProduct("Cariar of Red 300 gramm", 6338,2));
        order2.addItem(new WeigthProduct("Capelin middle", 520,1.325));

        Order order3 = new Order("26/12/2026");
        order3.addItem(new WeigthProduct("Beef", 997,2.958D));
        order1.addItem(new PieceProduct("Soda Pop 1L", 170,2));
        order3.addItem(new PieceProduct("bread white", 61,1));
        order3.addItem(new PieceProduct("Cherry cake",2500,1));
        order3.addItem(new WeigthProduct("Pinneaple", 590,2.05));
        order3.pay();

        Order order4 = new Order("99.99.99");

        ArrayList<Order> allOrders = new ArrayList<>();
        allOrders.add(order1);
        allOrders.add(order2);
        allOrders.add(order3);
        allOrders.add(order4);

        allOrders.stream().filter(p -> p.getOrderStatus() == OrderStatus.PAID).forEach(p-> p.printReceipt());

        System.out.println("Статистика заказнных продуктов\n");
        for(String item: Order.statistic.keySet()){
            System.out.println(item + " - " + Order.statistic.get(item));
        }
    }
}