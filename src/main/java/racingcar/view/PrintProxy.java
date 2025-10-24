package racingcar.view;
import racingcar.repository.CarRepository;


public class PrintProxy {

    private final CarRepository carRepository;
    private static final String MOVE = "-";

    public PrintProxy(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public void printResult() {

        carRepository.findAllName()
                .stream()
                .forEach(name -> {
                    System.out.print(name + " : ");
                    printDistance(findDistanceByName(name));
                });
        System.out.println();

    }

    private int findDistanceByName(String name) {
        return carRepository.findDistanceByName(name);
    }

    private static void printDistance(int distance) {
        System.out.println(moveDistance(distance));
    }

    private static String moveDistance(int distance) {
        return MOVE.repeat(distance);
    }
}
