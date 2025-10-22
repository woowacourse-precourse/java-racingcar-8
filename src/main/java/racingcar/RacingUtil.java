package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.Comparator;
import java.util.List;

public class RacingUtil {

    private static final int RANDOM_MIN = 0;
    private static final int RANDOM_MAX = 9;
    private static final int MOVE_THRESHOLD = 4;
    private static final char PROGRESS_CHAR = '-';

    private Boolean isRandomNumberAtLeastFour(int randomNumber) {
        return randomNumber >= MOVE_THRESHOLD;
    }

    private void tryMove(List<Car> cars) {
        for (Car car : cars) {
            final int randomNumber = Randoms.pickNumberInRange(RANDOM_MIN, RANDOM_MAX);
            if (isRandomNumberAtLeastFour(randomNumber)) {
                car.moveOneBlock();
            }
        }
    }

    private void showCurrentSituation(List<Car> participatedCars) {
        StringBuilder currentSituation = new StringBuilder();
        for (Car participatedCar : participatedCars) {
            currentSituation.append(participatedCar.getName()).append(" : ");
            for (int i = 0; i < participatedCar.getDistance(); i++) {
                currentSituation.append(PROGRESS_CHAR);
            }
            currentSituation.append("\n");
        }
        System.out.println(currentSituation);
    }
}
