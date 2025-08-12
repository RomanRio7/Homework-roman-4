package org.example.notify;

import java.util.*;

public class NotificationManager<T extends Notification> {
    private final List<T> list = new ArrayList<>();
    private final Map<Priority, List<T>> map = new HashMap<>();

    public void add(T notification) {
        boolean duplicate = list.stream()
                .anyMatch(n -> n.getId() == notification.getId());

        if (duplicate) {
            throw new DuplicateIdException(
                    "Уведомление с таким ID уже существует: " + notification.getId());
        }

        list.add(notification);

        map.computeIfAbsent(notification.getPriority(),
                k -> new ArrayList<>()).add(notification);
    }

    public Optional<T> find(int id) {
        return list.stream()
                .filter(n -> n.getId() == id)
                .findFirst();
    }

    public List<T> get(Priority priority) {
        return new ArrayList<>(map.getOrDefault(priority, Collections.emptyList()));
    }

    public void sendAll() {
        Sendable.sendAll(list);
    }
}
