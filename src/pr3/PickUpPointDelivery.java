package pr3;

public class PickUpPointDelivery implements IDelivery {
    @Override
    public void deliverOrder(Order order) {
        System.out.println("Заказ доступен для самовывоза");
    }
}
