package racingcar.view;
import racingcar.repository.CarRepository;


public class PrintProxy {

    private final CarRepository carRepository;
    private static final String MOVE = "-";

    public PrintProxy(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public void printResult() {

        for (String name : carRepository.findAllName()) {
            System.out.print(name + " : ");
            int distance = carRepository.findDistanceByName(name);
            String repeat = MOVE.repeat(distance);
            System.out.print(repeat);
            System.out.println();

        }
        System.out.println();
    }
}
