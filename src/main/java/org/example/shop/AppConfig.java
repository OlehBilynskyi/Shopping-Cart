package org.example.shop;

import org.springframework.context.annotation.ComponentScan;
// Імпортуємо @ComponentScan для автоматичного пошуку бінів.

import org.springframework.context.annotation.Configuration;
// Імпортуємо @Configuration для позначення класу як конфігураційного.

@Configuration
// Говоримо Spring: "Це конфігураційний клас".

@ComponentScan("org.example.shop")
// Spring шукатиме всі класи з @Component у пакеті org.example.shop
// і автоматично створюватиме біни.
public class AppConfig {
    // Пустий клас, бо вся логіка лише у анотаціях.
}
