package StructuralPattern.Bridge;

public class QRMessage extends notifications{

    public QRMessage(NotificationSender notificationSender){
        super(notificationSender);
    }

    @Override
    void sendMessage() {
       notificationSender.sendNotification();
    }
}
