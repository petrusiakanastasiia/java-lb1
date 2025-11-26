package ua.util;

import java.util.UUID;

public class Utils {

    public static void validateString(String value, String fieldName) {
        if (!ValidationHelper.isStringValid(value)) {
            throw new IllegalArgumentException("Помилка: Поле '" + fieldName + "' не може бути пустим.");
        }
    }

    public static void validatePrice(double price) {
        if (!ValidationHelper.isPriceValid(price)) {
            throw new IllegalArgumentException("Помилка: Ціна не може бути від'ємною.");
        }
    }

    public static void validateStock(int stock) {
        if (!ValidationHelper.isStockValid(stock)) {
            throw new IllegalArgumentException("Помилка: Кількість на складі не може бути від'ємною.");
        }
    }

    public static void validateEmail(String email) {
        if (!ValidationHelper.isEmailValid(email)) {
            throw new IllegalArgumentException("Помилка: Некоректний формат email.");
        }
    }

    public static String generateId() {
        return UUID.randomUUID().toString().substring(0, 8);
    }
}