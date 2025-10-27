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

    public void startRacing(Racing racing) {
        int moveTimes = racing.getMoveTimes();
        List<Car> participatedCars = racing.getCars();

        System.out.println("실행결과");
        for (int i = 0; i < moveTimes; i++) {
            tryMove(participatedCars);
            showCurrentSituation(participatedCars);
        }
        showWinner(participatedCars);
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

    private void showWinner(List<Car> participatedCars) {
        int longestDistance = participatedCars.stream().sorted(Comparator.comparingInt(Car::getDistance)).toList().getLast().getDistance();;
        for (Car participatedCar : participatedCars) {
            if (participatedCar.getDistance() == longestDistance) {
                System.out.println("최종 우승자 : " + participatedCar.getName());
            }
        }
    }
}
