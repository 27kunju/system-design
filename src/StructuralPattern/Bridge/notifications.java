package StructuralPattern.Bridge;

public abstract class notifications {

    NotificationSender notificationSender;

    public notifications(NotificationSender notificationSender){
        this.notificationSender = notificationSender;
    }

    abstract  void sendMessage();
}
