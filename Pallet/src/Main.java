//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    /*
    Pallet pallet1 = new Pallet("PLT-1");
    Pallet pallet2 = new Pallet("PLT-2");
    pallet1.addCargo(600);
    pallet1.addCargo(500);

    System.out.println("Pallets counts: " + Pallet.getTotalPallets());

     */

    /*
    BarcodeParser.parse("CELL-A12");
    BarcodeParser.parse("  ITEM-9339  ");
    BarcodeParser.parse("K59");
    BarcodeParser.parse("ITEM-985589643");

    System.out.println("Общее количесвто сканирований: " + BarcodeParser.getBarcodeCount());

     */

    /*
    LocalDate today = LocalDate.now();
    LocalDate productionDate = today.minusDays(10);
    LocalDate expirationDate = productionDate.plusDays(14);
    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    System.out.println("Дата производства: " + productionDate.format(formatter));
    System.out.println("Дата окончания срока годности:" + expirationDate.format(formatter));
    if(today.isAfter(expirationDate)) {
        System.out.println("Товар просрочен");
    } else {
        System.out.println("Товар свежий, можно продавать!");
    }

     */

    String rawDate = "23.12.2026";
    DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    LocalDate deliveryDate = LocalDate.parse(rawDate, formatter2);
    deliveryDate = deliveryDate.plusDays(3);
    System.out.println(deliveryDate.format(formatter2));
}
