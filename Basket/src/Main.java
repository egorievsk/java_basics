import java.sql.Array;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public static void main(String[] args) {
    /*
    int totalSum = 0;

    HashMap<String, Integer> prices = new HashMap<>();
    prices.put("Форель",1450);
    prices.put("Икра красная",12500); //2500 цена баночки пластиковой в которой от 100 до 200 грамм
    prices.put("Мандарины", 350); // цена на рынке в Егорьевске


    ArrayList<String> cart = new ArrayList<String>();
    cart.add("Форель");
    cart.add("Пикша");
    cart.add("Сёмга");
    cart.add("Икра красная");
    cart.add("Мандарины");
    cart.add("Майонез");
    cart.remove("Пикша");

    System.out.println("Basket count: " + cart.size());
    for (String product : cart){
        System.out.println("Товар в корзине: " + product);
    }

    for (String good : prices.keySet()) {
        System.out.println(good + " - " + prices.get(good));
        totalSum = totalSum + prices.get(good);
    }

    System.out.println("Итого по чеку: " + totalSum);

     */

    /*
    String nameDoc = "Приходная накладная № ";
    String rawDoc = "INV-2026-045";
    rawDoc = rawDoc.trim();
    if (rawDoc.startsWith("INV")){
        rawDoc = rawDoc.substring(4);
        System.out.println(nameDoc.concat(rawDoc));
    }

    String rawDate = "24.12.2026";
    DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    LocalDate date = LocalDate.parse(rawDate,dateTimeFormatter);
    date = date.plusDays(5);
    System.out.println(date.format(dateTimeFormatter));


    String[] startItems = {"Форель","Мойва","Икра"};
    ArrayList<String> list = new ArrayList<>(Arrays.asList(startItems));
    list.add("Сёмга");
    String[] newArray = list.toArray(new String[0]);
    System.out.println(newArray.length);
    for(String product : newArray) {
        System.out.println(product);
    }


    String[] days = {"Суббота","Воскресенье"};
    ArrayList<String> weekend = new ArrayList<>(Arrays.asList(days));
    weekend.add("Пятница");
    weekend.remove("Воскресенье");
    String[] finalDays = weekend.toArray(new String[0]);
    for(String day: finalDays) {
        System.out.println(day);
    }


    String shipDateStr = "26.12.2026";
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    LocalDate shipDate = LocalDate.parse(shipDateStr,formatter);
    shipDate = shipDate.plusDays(4);
    System.out.println("Date of shipping: " + shipDate.format(formatter));

    String[] route = {"Егорьевск","Воскресенск"};
    ArrayList<String> routeList = new ArrayList<>(Arrays.asList(route));
    routeList.add("Шатура");
    String[] finalRoute = routeList.toArray(new String[0]);
    for(String endPointRoute: finalRoute) {
        System.out.println(endPointRoute);
    }


    String tripDatewStr = "31.12.2026";
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    LocalDate date = LocalDate.parse(tripDatewStr, formatter);
    date = date.minusDays(2);
    System.out.println("Date of order: " + date.format(formatter));

    String[] passengers = {"Петров","Иванов"};
    ArrayList<String> passengersList = new ArrayList<>(Arrays.asList(passengers));
    passengersList.add("Сидоров");
    String[] finalPassengers = passengersList.toArray(new String[0]);
    for(String pass: finalPassengers) {
        System.out.println(pass);
    }
    *


    String startStr = "25.12.2026";
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    LocalDate date = LocalDate.parse(startStr,formatter);
    date = date.plusDays(6);
    String[] gifts = {"Книга","Часы"};
    ArrayList<String> giftList = new ArrayList<>(Arrays.asList(gifts));
    giftList.add("Шарф");
    String[] finalGift = giftList.toArray(new String[0]);
    for(String gift: finalGift) {
        System.out.println(gift);
    }
    Collection<String> collection = new ArrayList<>();
     */

    String text = "Java это очень круто всегда";
    String[] textArray = text.split(" ");
    int lengthArray = textArray.length - 1;
    for(int i = lengthArray; i > lengthArray / 2; i--){
        String temp = textArray[i];
        textArray[i] = textArray[lengthArray - i];
        textArray[lengthArray - i] = temp;
    }

    String s1 = "Форель";
    String s2 = new String("Форель");
    if (s1.equals(s2)) {
        System.out.println("Objects are equal at values");
    }

    if (s1 == s2) {
        System.out.println("Oblects are equal like as Objects");
    } else {
        System.out.println("Object s1 not like as object s2");
    }

    String[] aray = {"milk","oil butter"};
    Set<String> str = new HashSet<>();
    str.add("Fish");
    str.add("bread");
    str.addAll(List.of(aray));

    ArrayList<String> deliveries = new ArrayList<>();
    deliveries.add("Delivery #1");
    deliveries.add("Delivery #24546");
    deliveries.add("Delivery #24546");
    deliveries.add("Broadcast");
    deliveries.add("Movement");
    HashSet<String> hashSet = new HashSet<>();
    hashSet.addAll(deliveries);
    for (String del: hashSet) {
        System.out.println(del);
    }

}


