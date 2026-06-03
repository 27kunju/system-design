package StructuralPattern.Bridge;

public class TextMessage extends notifications{

    public TextMessage(NotificationSender notificationSender){
        super(notificationSender);
    }

    @Override
    void sendMessage() {
        notificationSender.sendNotification();
    }
}
