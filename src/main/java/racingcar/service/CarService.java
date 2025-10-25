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
        PrintUtil.printResultTitle();// "실행 결과" 출력

        startRace(attemptCount); // 자동차 경주 시작
    }

    private static String[] validateInput(String input) {
        Validator.validateInputPattern(input);// 입력패턴검증
        String[] carNames = parseToCarNames(input);
        Arrays.stream(carNames)// , 으로 파싱
                        .forEach(carName -> Validator.validateInputLength(carName));// 길이 검증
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

        for (String name : carRepository.findAllName()) {
            int random = Randoms.pickNumberInRange(0, 9);
            Car car = carRepository.findCarByName(name);
            if (random >= 4) {
                car.move(); // 4이상인 경우 전진
            }
            ConsoleOutput.printCarDistance(car.getName(), car.getDistance());// 자동차이름 , 거리 출력
            carRepository.save(name, car);// 변경된 거리 다시 저장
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

    private static String[] parseToCarNames(String input) {
        String[] carNames = InputParser.parse(input);
        return carNames;
    }

}
