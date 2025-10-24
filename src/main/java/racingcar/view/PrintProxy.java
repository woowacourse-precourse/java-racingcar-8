package racingcar.view;
import racingcar.repository.CarRepository;


public class PrintProxy {

    private static final PrintProxy printProxy = new PrintProxy(PrintTarget.getInstance(), CarRepository.getInstance());


    private final PrintTarget target;
    private final CarRepository carRepository;

    public static PrintProxy getInstance() {
        return printProxy;
    }


    private PrintProxy(PrintTarget target, CarRepository carRepository) {
        this.target = target;
        this.carRepository = carRepository;
    }

    public void printResult() {

        for (String name : carRepository.findAllName()) {
            System.out.print(name + " : ");
            int distance = carRepository.findDistanceByName(name);
            target.printCount(distance);//target 호출

        }
        System.out.println();
    }
}
