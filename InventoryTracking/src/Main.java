import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Main {
    public static void main(String[] arg){
        HashMap<String,Integer> stock = new HashMap<>();
        stock.put("Monitor", 5);
        stock.put("Mouse",20);
        stock.put("Keyboard",12);

        //sale monitor
        int val = stock.get("Monitor");
        val = val - 2;
        stock.replace("Monitor", val);

        if (!stock.containsKey("Notebook")){
            System.out.println("Ноутбуков нет в наличии");
        }

        for (String key: stock.keySet()) {
            System.out.println("Остаток по товару " + "'" + key + "'" + " - " + stock.get(key));
        }

        String[] incoming = {"Форель","Мойва","Форель","Сёмга","Мойва","Форель"};
        ArrayList<String> allItems = new ArrayList<>();
        Collections.addAll(allItems, incoming);
        //allItems.addAll(List.of(incoming)); //разный синтаксис при одном и том же методе
        Collections.shuffle(allItems);
        int countFish = Collections.frequency(allItems,"Форель");
        System.out.println(countFish);
        Collections.sort(allItems);
        HashSet<String> hashItems = new HashSet<>();
        hashItems.addAll(allItems);

        LocalDate date = LocalDate.now();
        date = date.plusDays(10);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        System.out.println(date.format(formatter));

        //TODO: попытка исключение/try catch

        String userInputPrice = "1450 руб";
        try {
            int price = Integer.parseInt(userInputPrice);
        } catch (NumberFormatException e) {
            System.out.println(e.getMessage());
            System.out.println("Ошибка: введите цену только цифрами!");
        } finally {
            //ты сообщил что он будет выполнен в любом случае, но он подсвечен серым, то есть НЕ будет.
            System.out.println("\nПроверка цены завершена. \n");
        }

        String notDate = "35.13.2026";
        try {
            LocalDate newDate = LocalDate.parse(notDate, formatter);
        } catch (DateTimeException e) {
            System.out.println(e.fillInStackTrace());
            System.out.println("\"Некорректная дата!\"");
        }

        //TODO: инкременты, декременты, регулярные выражения - regex
        int count = 10;
        System.out.println(count++);
        System.out.println(++count);

        String dirtyPrice = "Цена: 1450 руб,!";
        String priceString = dirtyPrice.replaceAll("[^0-9]","");
        try {
            int price = Integer.parseInt(priceString);
            System.out.println("Price: " + price);
        } catch (NumberFormatException e) {
            System.out.println("Ошибка преобразования числа.");
        }

        //TODO: повторение switch case
        OrderStatus status = OrderStatus.PAID;
        switch (status) {
            case OrderStatus.PAID ->
                    System.out.println("Ожидает оплаты"); //хотя paid это вроде прошедшее время he will pays i pay, they paid
            case OrderStatus.NEW -> System.out.println("Новый заказ");
            case OrderStatus.SHIPPED -> System.out.println("Поставлен");
        }
        switch (status) {
            case OrderStatus.NEW:
                System.out.println(status + "/" + status.getTitle());
            case OrderStatus.PAID:
                System.out.println(status + "/" + status.getTitle());
            default:
                System.out.println("нет подходящего статуса");
        }

        //используется пара ключ, значение, а не hashSet, где только значения
        HashMap<String, Integer> catalog = new HashMap<>();
        catalog.put("Trout", 1450);
        catalog.put("Capelin",570);
        catalog.put("Caviar", 22000); // в Metro Cash&Carry Новорязанское 23 км вчера 600 гр стоило 11250
        ArrayList purchases = new ArrayList<>();
        purchases.add("Trout");
        purchases.add("Capelin");
        purchases.add("Trout");
        HashSet<String> purchasesSet = new HashSet<>();
        purchasesSet.addAll(purchases);
        for(String item: purchasesSet) {
            System.out.println(item + ", цена: " + catalog.get(item));
        }

        //TODO: Extends (расширения), Interface, Abstract class (абстрактные классы)
        System.out.println("\n");
        double totalBasketSum = 0;
        PieceProduct product = new PieceProduct("Caviar of red 200 gramm", 5000,2);
        WeigthProduct weigthProduct = new WeigthProduct("Trout",1450,2.5D);
        PieceProduct bread = new PieceProduct("White bread",59,3);
        WeigthProduct capelin = new WeigthProduct("Capelin big size", 590, 1.236);

        ArrayList<Product> basket = new ArrayList<>();
        basket.add(product);
        basket.add(weigthProduct);
        weigthProduct.applyDiscount(10);
        basket.add(bread);
        basket.add(capelin);
        capelin.applyDiscount(3);

        for(Product p:basket) {
            totalBasketSum = totalBasketSum + p.getTotalPrice();
            p.printInfo();
        }
        System.out.printf("Basket total amount: " + totalBasketSum);

        System.out.println("\n");
        System.out.println("Item price over 3000 rubles:");
        basket.stream().filter(p -> p.getTotalPrice() > 3000).forEach(p -> p.printInfo());
    }
}
