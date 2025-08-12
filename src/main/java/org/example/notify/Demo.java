package org.example.notify;

public class Demo {
    public static void main(String[] args) {
        Notification[] notifications = new Notification[]{new EmailNotification("roman_sarsengaliyev@mail.ru", "Email message for Roman"), new SmsNotification("+79818719617", "SMS for Roma")};

        for(Notification n : notifications) {
            n.send();
        }

        System.out.println("Total notifications: " + notifications.length);
    }
}
