package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.model.Car;

import java.util.List;

public class Race {

    public static List<Car> runRace(List<Car> cars, int count) {
        System.out.println("실행 결과");
        for (int i = 0; i < count; i++) {
            moveAllCars(cars);
            System.out.println();
        }
        return cars;
    }

    private static void moveAllCars(List<Car> cars) {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.move(randomNumber);
            printCarPosition(car);
        }
    }

    private static void printCarPosition(Car car) {
        System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
    }
}
