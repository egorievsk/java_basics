public interface interfaceMonster {

    default void wrhiteName() {
        System.out.println("InterfaceMonster");
    }

    default String getNameInterface() {
        return getClass().getName();
    }
}
