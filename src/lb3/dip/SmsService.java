package lb3.dip;

public class SmsService implements MessageService {
    @Override
    public void sendMessage(String message) {
        System.out.println("Отправка SMS: " + message);
    }
}