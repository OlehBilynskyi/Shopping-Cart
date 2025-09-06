package org.example.shop;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
// Імпортуємо клас для створення Spring-контексту з конфігураційного класу.

import java.util.Scanner;
// Імпорт для читання введення користувача з консолі.

public class Main {
    public static void main(String[] args) {
        // Точка входу у програму

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);
        // Створюємо Spring-контекст за конфігурацією AppConfig.
        // Усі біни будуть ініціалізовані автоматично.

        ProductRepository repository = context.getBean(ProductRepository.class);
        // Отримуємо бін ProductRepository (singleton) для роботи з товарами.

        Scanner scanner = new Scanner(System.in);
        // Створюємо сканер для зчитування вводу користувача.

        while (true) {
            // Нескінченний цикл головного меню
            System.out.println("\n=== МЕНЮ ===");
            System.out.println("1. Показати всі товари");
            System.out.println("2. Новий кошик");
            System.out.println("0. Вихід");
            System.out.print("Виберіть дію: ");

            int choice = scanner.nextInt();
            // Зчитуємо число з консолі (вибір користувача).

            if (choice == 1) {
                // Показати всі товари
                System.out.println("Список товарів:");
                repository.findAll().forEach(System.out::println);
                // Виводимо усі товари з репозиторію.
            } else if (choice == 2) {
                // Створити новий кошик
                Cart cart = context.getBean(Cart.class);
                // Оскільки Cart — prototype, отримаємо **новий екземпляр** кожного разу.

                boolean cartMenu = true;
                // Флаг для циклу кошика

                while (cartMenu) {
                    System.out.println("\n=== КОШИК ===");
                    System.out.println("1. Додати товар");
                    System.out.println("2. Видалити товар");
                    System.out.println("3. Показати кошик");
                    System.out.println("0. Вихід у головне меню");
                    System.out.print("Ваш вибір: ");

                    int cartChoice = scanner.nextInt();
                    // Зчитуємо вибір дії в кошику.

                    switch (cartChoice) {
                        case 1 -> {
                            System.out.print("Введіть id товару: ");
                            int id = scanner.nextInt();
                            Product product = repository.findById(id);
                            cart.addProduct(product);
                        }
                        case 2 -> {
                            System.out.print("Введіть id товару: ");
                            int id = scanner.nextInt();
                            cart.removeProductById(id);
                        }
                        case 3 -> cart.showCart();
                        case 0 -> cartMenu = false; // Вихід з кошика
                        default -> System.out.println("Невірна команда!");
                    }
                }
            } else if (choice == 0) {
                // Вихід з програми
                System.out.println("Завершення програми");
                context.close();
                break;
            } else {
                System.out.println("Невірна команда!");
            }
        }
    }
}
