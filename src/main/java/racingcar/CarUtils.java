package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class CarUtils {

    public static void raceCars(List<Car> cars) {
        for (Car car : cars) {
            int num = Randoms.pickNumberInRange(0, 9);
            System.out.println(car.race(num));
        }
    }

    public static void printCars(int round, List<Car> cars) {
        System.out.println("실행 결과");
        for (int i = 0; i < round; i++) {
            CarUtils.raceCars(cars);
            System.out.println("\n");
        }
    }
}
