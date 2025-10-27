package racingcar.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class Record {
    private final Map<Car, Integer> carScore = new LinkedHashMap<>();

    private Record() {
    }

    public static Record of() {
        return new Record();
    }

    public void addScore(Car car, int score) {
        carScore.put(car, score);
    }

    public Map<Car, Integer> getScore() {
        return this.carScore;
    }
}
