//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public static void main(String[] args) {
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
}

