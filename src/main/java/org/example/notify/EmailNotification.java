package org.example.notify;

public class EmailNotification extends Notification {
    private String email;

    public EmailNotification(String email, String message) {
        super(message, Priority.HIGH);
        this.email = email;
    }

    public String getEmail() {
        return this.email;
    }

    @Override
    public void send() {
        System.out.printf("Отправка e-mail на адрес %s: %s (приоритет: %s)%n",
                this.email, getMessage(), getPriority());
    }
}
