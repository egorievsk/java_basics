import java.util.Locale;

public class BarcodeParser {
    private static final String PREFIX_CELL = "CELL-";
    private static final String PREFIX_ITEM = "ITEM-";
    //private final String barcode; //предполагается что Barcode при созданиии более не меняется исходя из GS1, однако из условий задачи он может быть только статистический но подвержен изменению
    private static int barcodeCount;

    public static void parse(String barcode) {
        barcode = barcode.trim().strip();

        if(barcode.startsWith(PREFIX_CELL)) {
            System.out.println("Ячейка склада: " + barcode.replace(PREFIX_CELL,""));
        } else if (barcode.startsWith(PREFIX_ITEM)){
            System.out.println("Товар с артикулом: " + barcode.substring(5));
        } else {
            System.out.println("Отсканирован неизвестный штрихкод!");
        }
        barcodeCount++;
    }

    public static int getBarcodeCount() {
        return barcodeCount;
    }
}
