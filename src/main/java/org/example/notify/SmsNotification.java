package org.example.notify;

public class SmsNotification extends Notification {
    private String phone;

    public SmsNotification(String phone, String message) {
        super(message, Priority.LOW);
        this.phone = phone;
    }

    public String getPhone() {
        return this.phone;
    }

    @Override
    public void send() {
        System.out.printf("Отправка SMS на номер %s: %s (приоритет: %s)%n",
                this.phone, getMessage(), getPriority());
    }
}
