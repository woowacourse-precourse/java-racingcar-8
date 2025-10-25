package racingcar.model;


import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import racingcar.constant.Constants;
import racingcar.validator.CarValidators;

public class Cars {
    private final List<Car> cars;
    private final int playCount;

    public Cars(Builder builder) {
        this.cars = builder.cars;
        this.playCount = builder.playCount;
    }

    public static class Builder {
        private List<Car> cars = new ArrayList<>();
        private int playCount;

        public Builder cars(List<Car> cars) {
            this.cars = cars;
            return this;
        }

        public Builder playCount(int playCount) {
            this.playCount = playCount;
            return this;
        }

        public Cars build() {
            return new Cars(this);
        }
    }

    public List<String> getWinners() {
        List<Car> sorted = new ArrayList<>(cars);
        sorted.sort(Comparator.comparing(Car::getScore).reversed());

        int winnerScore = sorted.getFirst().getScore();

        return sorted.stream().filter(car -> car.getScore() == winnerScore).map(Car::getName).toList();
    }

    public List<List<Car>> gamePlay(int plays) {
        List<List<Car>> snapShots = new ArrayList<>(plays);
        if (CarValidators.checkPlayCount(plays)) {
            for (int i = 0; i < plays; i++) {
                allMoveTry();
                snapShots.add(this.snapshot());
            }
        }
        return snapShots;
    }

    private List<Car> snapshot() {
        return cars.stream().map(car -> new Car.Builder().name(car.getName()).score(car.getScore()).build()).toList();
    }

    public List<Car> getCars() {
        return cars;
    }

    public int getPlayCount() {
        return playCount;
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
