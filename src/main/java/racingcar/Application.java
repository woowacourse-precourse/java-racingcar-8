package racingcar;

import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {

        // 1. 입력 받기
        String[] carNames = Input.readCars();
        int tryCount = Input.readTry();

        // 2. 자동차 객체 생성
        List<Car> carList = Arrays.stream(carNames)
                .map(String::trim)
                .map(Car::getInstance)
                .toList();

        Cars cars = Cars.getInstance(carList);

        // 3. 게임 실행
        Racing racingGame = Racing.getInstance(cars, tryCount);
        racingGame.start();

        // 4. 우승자 출력
        Output.printWinners(cars.getWinners());

    }
}
