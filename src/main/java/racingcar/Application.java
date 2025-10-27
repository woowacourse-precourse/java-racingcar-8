package racingcar;

import racingcar.input.ConsoleReader;
import racingcar.input.Input;
import racingcar.input.Reader;
import racingcar.racing.Car;
import racingcar.racing.Racing;

import java.util.List;
import java.util.stream.Collectors;

public class Application {
    public static void main(String[] args) {
        Reader reader = new ConsoleReader();
        Input input = Input.inputProcess(reader);

        List<Car> cars = createCars(input.carNames());
        Racing racing = new Racing(cars, input.round());
        racing.start();
    }

    /**
     * 자동차 이름 리스트로부터 Car 객체 리스트를 생성합니다.
     * @param carNames 자동차 이름 리스트
     * @return Car 객체 리스트
     */
    private static List<Car> createCars(List<String> carNames) {
        return carNames.stream()
                .map(Car::createCar)
                .collect(Collectors.toList());
    }
}