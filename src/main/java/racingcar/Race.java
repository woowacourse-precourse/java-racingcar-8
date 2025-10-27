package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;

public class Race {

    void start(int trys, ArrayList<Car> cars) {

        System.out.println("실행 결과");
        for (int i = 0; i < trys; i++) {


            cars.stream()
                    .filter(car -> Randoms.pickNumberInRange(0, 9) >= 4)
                    .forEach(car -> {
                        car.increasePoint();
                        System.out.println(car.getName() + " : " + "-".repeat(car.getPoint()));
                    });

        }

        System.out.println();
    }
}
