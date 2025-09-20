package hw3.dip;

public class DipMain {
    public static void main(String[] args) {
        MessageSender email = new EmailSender();
        MessageSender sms = new SmsSender();

        NotificationService emailNotification = new NotificationService(email);
        NotificationService smsNotification = new NotificationService(sms);

        emailNotification.sendNotification("Your order is confirmed!");
        smsNotification.sendNotification("Your OTP code is 1234");
    }
}