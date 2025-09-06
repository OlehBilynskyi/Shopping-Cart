package org.example.shop;

import org.springframework.context.annotation.Scope;
// Імпортуємо анотацію @Scope для вказівки типу біну.

import org.springframework.stereotype.Component;
// Імпортуємо @Component для створення біну Spring.

import java.util.ArrayList;
import java.util.List;
// Імпортуємо ArrayList і List для зберігання товарів у кошику.

@Component
@Scope("prototype")
// @Component — Spring створює бін цього класу.
// @Scope("prototype") — кожен раз, коли ми викликаємо getBean(Cart.class), створюється **новий об'єкт**.

public class Cart {
// Клас Cart представляє кошик покупця.

    private final List<Product> items = new ArrayList<>();
    // Список items зберігає товари в кошику.
    // final — список не замінюємо, але можемо додавати/видаляти товари.

    public void addProduct(Product product) {
        // Метод для додавання товару у кошик.
        if (product != null) {
            // Перевіряємо, чи товар існує (не null).
            items.add(product);
            // Додаємо товар у список items.
            System.out.println("Додано: " + product.getName());
            // Виводимо повідомлення, що товар додано.
        } else {
            System.out.println("Товар не знайдено!");
            // Якщо product = null, повідомляємо користувача.
        }
    }

    public void removeProductById(int id) {
        // Метод для видалення товару з кошика за id.
        boolean removed = items.removeIf(p -> p.getId() == id);
        // removeIf видаляє товари, де умова true, і повертає true, якщо щось видалено.

        if (removed) {
            System.out.println("Товар з id=" + id + " видалено з кошика");
        } else {
            System.out.println("У кошику немає товару з id=" + id);
        }
    }

    public void showCart() {
        // Метод для показу вмісту кошика.
        if (items.isEmpty()) {
            System.out.println("Кошик порожній");
        } else {
            System.out.println("Товари у кошику:");
            items.forEach(System.out::println);
            // Проходимо по списку і друкуємо кожен товар (викликається toString).
        }
    }
}
