package org.example.notify;

import java.util.List;
import java.util.Optional;

public class Demo2 {
    public static void main(String[] args) {
        NotificationManager<Notification> manager = new NotificationManager<>();

        EmailNotification email1 = new EmailNotification("user1@example.com", "Добро пожаловать!");
        SmsNotification sms1 = new SmsNotification("+79990001122", "Ваш код: 1234");
        EmailNotification email2 = new EmailNotification("user2@example.com", "Подтвердите почту");

        manager.add(email1);
        manager.add(sms1);
        manager.add(email2);

        try {
            manager.add(email1);
        } catch (DuplicateIdException e) {
            System.out.println("⚠ Ошибка: " + e.getMessage());
        }

        System.out.println("\nУведомления с высоким приоритетом:");
        List<Notification> highPriority = manager.get(Priority.HIGH);
        highPriority.forEach(System.out::println);

        int searchId = sms1.getId();
        System.out.println("\nПоиск уведомления с id = " + searchId);
        Optional<Notification> found = manager.find(searchId);
        found.ifPresentOrElse(
                n -> {
                    System.out.println("Найдено: " + n);
                    n.sendWithLogging();
                },
                () -> System.out.println("Не найдено.")
        );

        System.out.println("\nОтправка всех уведомлений:");
        manager.sendAll();
    }
}