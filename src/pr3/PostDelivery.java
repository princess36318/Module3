package pr3;

public class PostDelivery implements IDelivery {
    @Override
    public void deliverOrder(Order order) {
        System.out.println("Заказ отправлен почтой");
    }
}
