import java.util.List;
import java.util.Map;


public class Main {
    public static void main(String[] args) {
        Delivery delivery = new Delivery();

        Parcel p1 = new Parcel("TR001", "Moscow", 1500, 50000, false);
        Parcel p2 = new Parcel("TR002", "Moscow", 3000, 120000, false);
        Parcel p3 = new Parcel("TR003", "SPB", 500, 20000, true);
        Parcel p4 = new Parcel("TR004", "Moscow", 1000, 40000, false);
        Parcel p5 = new Parcel("TR005", "Kazan", 2500, 90000, false);

        delivery.add(p1);
        delivery.add(p2);
        delivery.add(p3);
        delivery.add(p4);
        delivery.add(p5);

        System.out.println("--- Поиск и удаление ---");
        System.out.println("Поиск TR002: " + delivery.findByTrackNumber("TR002").orElse(null));
        System.out.println("Поиск TR999: " + delivery.findByTrackNumber("TR999").orElse(null));
        System.out.println("Удаление TR003: " + delivery.remove("TR003"));
        System.out.println("Удаление TR003 ещё раз: " + delivery.remove("TR003"));

        System.out.println("\n--- Все посылки ---");
        delivery.getAll().forEach(System.out::println);

        System.out.println("\n--- Недоставленные в Moscow (по убыванию веса) ---");
        System.out.println(delivery.undeliveredTo("Moscow"));

        System.out.println("\n--- Группировка по городам ---");
        Map<String, List<Parcel>> grouped = delivery.groupByCity();
        grouped.forEach((city, list) -> System.out.println(city + ": " + list));

        System.out.println("\n--- Обработка ошибок ---");

        try {
            Parcel badParcel = new Parcel("", "Moscow", 100, 500, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Поймали ошибку конструктора: " + e.getMessage());
        }

        try {
            delivery.add(new Parcel("TR001", "London", 100, 500, false));
        } catch (IllegalArgumentException e) {
            System.out.println("Поймали ошибку дубликата: " + e.getMessage());
        }
    }
}