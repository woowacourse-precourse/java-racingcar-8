package racingcar.model;


import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.constant.Constants;
import racingcar.validator.CarValidators;

public class Cars {
    private final List<Car> cars;

    public Cars(Builder builder) {
        this.cars = builder.cars;
    }

    public static class Builder {
        private List<Car> cars = new ArrayList<>();

        public Cars build(List<Car> cars) {
            this.cars = cars;
            return new Cars(this);
        }
    }

    public List<Car> getWinners() {
        List<Car> sorted = new ArrayList<>(cars);
        sorted.sort(Comparator.comparing(Car::getScore).reversed());

        int winnerScore = sorted.getFirst().getScore();

        return sorted.stream().filter(car -> car.getScore() == winnerScore).toList();
    }

    public void gamePlay(int plays) {
        if (CarValidators.checkPlayCount(plays)) {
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
