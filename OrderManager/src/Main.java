import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

        System.out.println("Статистика заказанных продуктов\n");
        String textReceipt = "Статистика заказанных продуктов\n";
        for(String item: Order.statistic.keySet()){
            System.out.println(item + " - " + Order.statistic.get(item));
        }

        Path path = Path.of("E:/reciept.txt");
        try {
            textReceipt = textReceipt + "\n";
            textReceipt = textReceipt + order3.getListProducts();
            Files.writeString(path, textReceipt);
        } catch (IOException e) {
            System.out.println("Не получилось записать файл: " + path);
        }

        try {
            List<String> readReceipt = Files.readAllLines(path, StandardCharsets.UTF_8);
            readReceipt.stream().forEach(p-> System.out.println(p));
        } catch(IOException e) {
            System.out.println("Не получилось прочитать файл: " + path);
        }

//        HttpClient client = HttpClient.newHttpClient();
//        HttpRequest request = HttpRequest.newBuilder().uri(URI.create("https://frankfurter.dev")).build();
//        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString(),System.out.println("Code status:" + response.statusCode());
//        System.out.println("Body request:" + response.body());

//test
    }
}
