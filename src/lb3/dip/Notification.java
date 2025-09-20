package lb3.dip;

public class Notification {
    private final MessageService messageService;

    // Внедрение зависимости через конструктор
    public Notification(MessageService messageService) {
        this.messageService = messageService;
    }

    public void send(String message) {
        messageService.sendMessage(message);
    }
}