public class Pallet {
    public static final double MAX_WEIGHT = 1000.0;
    private final String barcode;
    private double currentWeight;
    private static int totalPallets = 0;

    Pallet(String barcode) {
        this.barcode = barcode;
        totalPallets++;
    }

    public  void addCargo(double weight) {
        if (currentWeight + weight > MAX_WEIGHT) {
            System.out.println("Перегруз! Превышен лимит " + MAX_WEIGHT + " кг.");
        } else {
            currentWeight = currentWeight + weight;
            System.out.println("Груз добавлен. Текущий вес: " + currentWeight);
        }
    }

    public String getBarcode() {
        return barcode;
    }

    public static int getTotalPallets() {
        return totalPallets;
    }
}
