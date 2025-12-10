package com.akash.lldpractise.ridesharing;

public interface NotificationSubject {
    void addNotificationObserver(NotificationObserver observer);
    void removeNotificationObserver(NotificationObserver observer);
    void notifyAll(Notification notification);
}
