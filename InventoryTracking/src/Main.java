import java.util.HashMap;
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
    }
}
