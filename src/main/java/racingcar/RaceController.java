package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;

public class RaceController {
    private List<Car> cars = new ArrayList<>();
    private final CarFactory carFactory;

    public RaceController(CarFactory carFactory) {
        this.carFactory = carFactory;
    }

    private void move() {
        for (Car car : cars) {
            int number = Randoms.pickNumberInRange(0, 9);
            if (number >= 4) {
                car.advanceStep();
            }
        }
    }


}
