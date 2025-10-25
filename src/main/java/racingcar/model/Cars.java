package racingcar.model;


import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import racingcar.constant.Constants;
import racingcar.util.Separators;
import racingcar.validator.CarValidators;

public class Cars {
    private final List<Car> cars;

    public Cars(Builder builder) {
        this.cars = builder.cars;
    }

    public static class Builder {
        private List<Car> cars = new ArrayList<>();

        public Cars build(String carNames) {
            List<Car> cars = Separators.Car(Separators.deleteEmpty(carNames));
            if (CarValidators.checkCarCount(cars)) {
                this.cars = cars;
            }
            return new Cars(this);
        }
    }

    public List<Car> getWinners() {
        cars.sort(Comparator.comparing(Car::getScore).reversed());
        int winnerScore = cars.getFirst().getScore();

        return cars.stream().filter(car -> car.getScore() == winnerScore).toList();
    }

    public void gamePlay(int plays) {
        if (CarValidators.checkCarCount(cars)) {
            for (int i = 0; i < plays; i++) {
                allMoveTry();
            }
        }
    }

    private void allMoveTry() {
        cars.forEach(car -> {
            if (moveSuccess()) {
                car.move();
            }
        });
    }

    private boolean moveSuccess() {
        return Randoms.pickNumberInRange(0, 9) >= Constants.MOVE_SUCCESS_CONDITION;
    }
}
