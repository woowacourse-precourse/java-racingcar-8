package racingcar.service;

import racingcar.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class CarService {
    private List<Car> cars = new ArrayList<>();

    public List<Car> separateCar(String carNames) {
        StringTokenizer carTokenizer = new StringTokenizer(carNames, ",");

        while (carTokenizer.hasMoreTokens()) {
            String carName = carTokenizer.nextToken();
            checkCarName(carName);
            Car car = new Car(carName, 0);
            cars.add(car);
        }
        return cars;
    }

    public void checkCarName(String carName) {
        if (carName.length() > 5) {
            invalidArgument();
        }
        String regex = "[^a-zA-Z0-9가-힣ㄱ-ㅎㅏ-ㅣ]";
        if (!carName.matches(regex)) {
            invalidArgument();
        }
    }

    public void invalidArgument() {
        throw new IllegalArgumentException("잘못된 문자열을 입력하셨습니다.");
    }

}
