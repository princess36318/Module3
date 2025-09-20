package pr3;

public class CourierDelivery implements IDelivery {
    @Override
    public void deliverOrder(Order order) {
        System.out.println("Заказ доставлен курьером");
    }
}
