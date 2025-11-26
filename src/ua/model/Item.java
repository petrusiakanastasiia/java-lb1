package ua.model;

import ua.util.Utils;
import java.util.Objects;

public class Item extends BaseEntity {
    private String name;
    private double price;
    private int stock;

    private Item(String name, double price, int stock) {
        super(); // Виклик конструктора базового класу (створення ID)
        setName(name);
        setPrice(price);
        setStock(stock);
    }

    public static Item createItem(String name, double price, int stock) {
        return new Item(name, price, stock);
    }

    public String getName() { return name; }

    public void setName(String name) {
        Utils.validateString(name, "Назва товару");
        this.name = name;
    }

    public double getPrice() { return price; }

    public void setPrice(double price) {
        Utils.validatePrice(price);
        this.price = price;
    }

    public int getStock() { return stock; }

    public void setStock(int stock) {
        Utils.validateStock(stock);
        this.stock = stock;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Item item = (Item) o;
        return Double.compare(item.price, price) == 0 &&
                Objects.equals(name, item.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, price);
    }

    @Override
    public String toString() {
        return String.format("Item [ID: %s, Name: %s, Price: %.2f, Stock: %d]", id, name, price, stock);
    }
}