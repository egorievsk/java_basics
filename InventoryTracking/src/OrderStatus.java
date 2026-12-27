public enum OrderStatus {
    NEW("Новый"),
    PAID("Оплачен"),
    SHIPPED("Поставлен");

    private final String title;

    OrderStatus(String title){
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}
