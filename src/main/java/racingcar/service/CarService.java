package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.CarFactory;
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


    public void initCars(String input, int attemptCount) {

        Validator.validateInputPattern(input);// 입력패턴검증
        String[] carNames = parseToCarNames(input);
        Arrays.stream(carNames)// , 으로 파싱
                        .forEach(carName -> Validator.validateInputLength(carName));// 길이 검증

        List<Car> cars = CarFactory.makeCars(carNames);

        carRepository.saveAll(cars);

        PrintUtil.printResultTitle();// "실행 결과" 출력

        startRace(attemptCount);
    }

    private void startRace(int attemptCount) {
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

    private void moveCarsOnce() {

        for (String name : carRepository.findAllName()) {
            int random = Randoms.pickNumberInRange(0, 9);
            if (random < 4) continue; // 4이하면 작업수행 X

            carRepository.updateDistance(name);
        }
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

}
