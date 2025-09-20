package lb3.dip;

public class DipMain {
    public static void main(String[] args) {
        MessageService email = new EmailService();
        MessageService sms = new SmsService();

        Notification emailNotification = new Notification(email);
        Notification smsNotification = new Notification(sms);

        emailNotification.send("Ваш заказ подтверждён!");
        smsNotification.send("Код подтверждения: 1234");
    }
}