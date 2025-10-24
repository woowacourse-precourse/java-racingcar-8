package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.entity.Car;
import racingcar.repository.CarRepository;
import racingcar.util.InputParser;
import racingcar.util.Validator;
import racingcar.view.PrintUtil;

import java.util.Arrays;
import java.util.List;

public class CarService {

    private final CarRepository carRepository;
    private final Validator validator;
    private final PrintUtil printProxy;


    public CarService(CarRepository carRepository, Validator validator, PrintUtil printProxy) {
        this.carRepository = carRepository;
        this.validator = validator;
        this.printProxy = printProxy;
    }


    public void startRace(String input, int attemptCount) {

        Validator.validateInputPattern(input);// 입력패턴검증
        String[] carNames = parseToCarNames(input);
        Arrays.stream(carNames)// , 으로 파싱
                        .forEach(carName -> Validator.validateInputLength(carName));// 길이 검증


        Arrays.stream(carNames)
                        .map(carName -> new Car(carName, 0))
                                .toList();


        PrintUtil.printResultTitle();
        for (int i = 0; i < attemptCount; i++) {
            moveCarsOnce();
            printResult();
        }
    }

    private static String[] parseToCarNames(String input) {
        String[] carNames = InputParser.parse(input);
        return carNames;
    }

    public void printResult() {
        carRepository.findAllName()
                .stream()
                .forEach(name -> {
                    System.out.print(name + " : ");
                    int distance = carRepository.findDistanceByName(name);
                    PrintUtil.moveDistance(distance);
                });
        System.out.println();
    }

    public void initAllCars(String name) {

        Car car = new Car(name, 0);

    }

    private void moveCarsOnce() {

        for (String name : carRepository.findAllName()) {
            int random = Randoms.pickNumberInRange(0, 9);
            if (random < 4) continue; // 4이하면 작업수행 X
            carRepository.save(name);// 4초과 이면 1 증가하는 로직 -> 이름 변경필요
        }
    }

    public List<String> findMaxDistanceCars() {
        return carRepository.findAllMaxCar();
    }


    public static String joinWithNames(List<String> names) {
        return String.join(",", names);
    }


    public String getFinalWinners() {
        return joinWithNames(findMaxDistanceCars());
    }

}
