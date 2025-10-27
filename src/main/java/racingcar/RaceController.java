package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.List;
import racingcar.utility.ConsoleView;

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

    private void showRaceStatus() {
        List<String> statusLines = new ArrayList<>();
        for (Car car : cars) {
            String line = car.getName() + " : " + "-".repeat(car.getProgress());
            statusLines.add(line);
        }
        ConsoleView.printRaceStatus(statusLines);
    }


}
