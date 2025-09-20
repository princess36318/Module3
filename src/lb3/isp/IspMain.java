package lb3.isp;

public class IspMain {
    public static void main(String[] args) {
        HumanWorker human = new HumanWorker();
        RobotWorker robot = new RobotWorker();

        System.out.println("=== Human ===");
        human.work();
        human.eat();
        human.sleep();

        System.out.println("=== Robot ===");
        robot.work();
    }
}