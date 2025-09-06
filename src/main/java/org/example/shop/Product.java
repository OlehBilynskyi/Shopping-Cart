package org.example.shop;

public class Product {
// Оголошуємо публічний клас Product (його можна використовувати з інших пакетів).
// Product — це сутність "товар".

    private final int id;
    // Поле id (тип int).
    // final означає, що значення задається один раз у конструкторі і не змінюється.
    // Це унікальний ідентифікатор товару.

    private final String name;
    // Поле name (тип String).
    // final — теж незмінне після створення.
    // Тут зберігається назва товару.

    private final double price;
    // Поле price (тип double).
    // final — незмінне.
    // Тут зберігається ціна товару.

    public Product(int id, String name, double price) {
        // Конструктор класу (викликається при створенні нового товару).
        // Приймає три параметри: id, name, price.

        this.id = id;
        // this.id — це поле класу (зліва).
        // = id — це параметр конструктора (справа).
        // Присвоюємо значення параметра у поле.

        this.name = name;
        // Аналогічно, зберігаємо передану назву товару у поле name.

        this.price = price;
        // Аналогічно, зберігаємо передану ціну товару у поле price.
    }

    public int getId() {
        // Геттер для id (доступ ззовні).
        return id;
        // Повертаємо значення поля id.
    }

    public String getName() {
        // Геттер для name.
        return name;
        // Повертаємо значення поля name.
    }

    public double getPrice() {
        // Геттер для price.
        return price;
        // Повертаємо значення поля price.
    }

    @Override
    // Анотація @Override означає, що ми перевизначаємо метод toString з класу Object.

    public String toString() {
        // Метод toString повертає текстове представлення товару.
        return id + ". " + name + " - " + price + " грн";
        // Склеюємо рядок: наприклад, "1. Ноутбук - 25000 грн".
    }
}
