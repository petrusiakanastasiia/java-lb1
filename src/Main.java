import ua.model.Customer;
import ua.model.Item;
import ua.util.Utils;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== 1. Створення об'єктів через Factory Method та конструктор ===");

        Item laptop = Item.createItem("MacBook Pro", 2500.00, 10);
        System.out.println("Створено: " + laptop);

        Customer customer = Customer.registerNew("Олег", "Петренко", "oleg@example.com");
        System.out.println("Створено: " + customer);

        System.out.println("\n=== 2. Демонстрація роботи валідації (негативний сценарій) ===");

        try {
            System.out.println("Спроба встановити ціну -100...");
            laptop.setPrice(-100);
        } catch (IllegalArgumentException e) {
            System.out.println("ПЕРЕХОПЛЕНО ПОМИЛКУ: " + e.getMessage());
        }

        try {
            System.out.println("Спроба створити клієнта без @ в email...");
            Customer invalidUser = new Customer("Іван", "Іванов", "invalid_email");
        } catch (IllegalArgumentException e) {
            System.out.println("ПЕРЕХОПЛЕНО ПОМИЛКУ: " + e.getMessage());
        }

        System.out.println("\n=== 3. Перевірка методів equals() та hashCode() ===");

        Item laptop2 = Item.createItem("MacBook Pro", 2500.00, 5);
        System.out.println("Товар 1: " + laptop);
        System.out.println("Товар 2: " + laptop2);
        System.out.println("Чи рівні вони? -> " + laptop.equals(laptop2));
        System.out.println("HashCode 1: " + laptop.hashCode());
        System.out.println("HashCode 2: " + laptop2.hashCode());

        System.out.println("\n=== 4. Доступ до protected полів (через getter базового класу) ===");
        System.out.println("ID товару (з BaseEntity): " + laptop.getId());

        System.out.println("\n=== 5. Використання Utils (Public) який приховує ValidationHelper (Package-private) ===");
        try {
            Utils.validateString("", "Тестове поле");
        } catch (Exception e) {
            System.out.println("Utils спрацював: " + e.getMessage());
        }
    }
}