package lb3.isp;

public class HumanWorker implements IWork, IEat, ISleep {
    @Override
    public void work() {
        System.out.println("Человек работает.");
    }

    @Override
    public void eat() {
        System.out.println("Человек ест.");
    }

    @Override
    public void sleep() {
        System.out.println("Человек спит.");
    }
}