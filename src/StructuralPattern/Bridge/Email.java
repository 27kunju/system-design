package StructuralPattern.Bridge;

public class Email implements  NotificationSender{
    @Override
    public void sendNotification() {
        System.out.println("sending an email");
    }
}
