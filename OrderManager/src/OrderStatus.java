import java.util.SplittableRandom;

public enum OrderStatus {
    NEW("Новый"),
    PAID("Оплачен"),
    CANCELLED("Отменён");

    private final String title;

    OrderStatus(String title){
        this.title = title;
    }

    public String getTitle(){
        return this.title;
    }
}
