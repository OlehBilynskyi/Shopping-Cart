package org.example.shop;

import org.springframework.stereotype.Component;
// Імпортуємо анотацію @Component з Spring.
// Вона дозволяє Spring створювати об'єкт класу автоматично (як бін).

import java.util.ArrayList;
// Імпорт класу ArrayList для списку товарів.

import java.util.List;
// Імпорт інтерфейсу List для роботи зі списками.

@Component
// Анотація Spring. Говорить: "створи один екземпляр цього класу на весь додаток" (Singleton).

public class ProductRepository {
// Клас ProductRepository — репозиторій для роботи з товарами.
// Зберігає список товарів та дозволяє виконувати CRUD-операції.

    private final List<Product> products = new ArrayList<>();
    // Створюємо приватний список товарів products.
    // final означає, що сам список не буде замінений на інший, але ми можемо додавати/видаляти елементи.
    // ArrayList — реалізація списку, яка дозволяє зберігати товари у порядку додавання.

    public ProductRepository() {
        // Конструктор класу, викликається при створенні біну Spring.

        products.add(new Product(1, "Ноутбук", 25000));
        // Додаємо перший товар з id=1, назвою "Ноутбук", ціною 25000.

        products.add(new Product(2, "Смартфон", 15000));
        // Додаємо другий товар.

        products.add(new Product(3, "Навушники", 2000));
        // Додаємо третій товар.

        products.add(new Product(4, "Монітор", 8000));
        // Додаємо четвертий товар.
    }

    public List<Product> findAll() {
        // Метод для отримання всіх товарів.
        return products;
        // Повертаємо список products.
    }

    public Product findById(int id) {
        // Метод для пошуку товару за id.
        return products.stream()
                // Створюємо потік даних зі списку products.
                .filter(p -> p.getId() == id)
                // Фільтруємо: беремо тільки ті товари, у яких p.getId() дорівнює id.
                .findFirst()
                // Беремо перший знайдений товар.
                .orElse(null);
        // Якщо нічого не знайдено, повертаємо null.
    }

    public void addProduct(Product product) {
        // Метод для додавання нового товару у список.
        products.add(product);
        // Додаємо product у список products.
    }

    public boolean removeById(int id) {
        // Метод для видалення товару за id.
        return products.removeIf(p -> p.getId() == id);
        // removeIf проходить по списку і видаляє елементи, де умова true.
        // Повертає true, якщо хоч один елемент видалено.
    }
}
