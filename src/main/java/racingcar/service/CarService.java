package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.CarFactory;
import racingcar.entity.Car;
import racingcar.repository.CarRepository;
import racingcar.util.InputParser;
import racingcar.util.Validator;
import racingcar.util.PrintUtil;
import racingcar.view.ConsoleOutput;

import java.util.Arrays;
import java.util.List;

public class CarService {

    private final CarRepository carRepository;


    public CarService(CarRepository carRepository) {
        this.carRepository = carRepository;
    }

    public void initCars(String input, int attemptCount) {
        String[] carNames = validateInput(input);

        List<Car> cars = CarFactory.makeCars(carNames);
        carRepository.saveAll(cars);
        PrintUtil.printResultTitle();

        startRace(attemptCount);
    }

    private static String[] validateInput(String input) {
        Validator.validateInputPattern(input);
        String[] carNames = parseToCarNames(input);
        Arrays.stream(carNames)// , 으로 파싱
                        .forEach(carName -> Validator.validateInputLength(carName));
        return carNames;
    }

    private void startRace(int attemptCount) {
        ConsoleOutput.printResultMessage();


        for (int i = 0; i < attemptCount; i++) {
            moveCarsOnce();
            System.out.println();
        }
    }


    private void moveCarsOnce() {

        carRepository.findAllName()
                .stream()
                .forEach(this::moveCarIfPossible);
    }

    private void moveCarIfPossible(String name) {
        Car car = carRepository.findCarByName(name);

        if (Randoms.pickNumberInRange(0, 9) >= 4) {
            car.move();
        }
        ConsoleOutput.printCarDistance(car.toString());
        carRepository.save(name, car);
    }

    public List<String> findMaxDistanceCars() {
        return carRepository.findAllMaxCarName();
    }


    public static String joinWithNames(List<String> names) {
        return String.join(",", names);
    }


    public String getFinalWinners() {
        return joinWithNames(findMaxDistanceCars());
    }

    private static String[] parseToCarNames(String input) {
        String[] carNames = InputParser.parse(input);
        return carNames;
    }

}
