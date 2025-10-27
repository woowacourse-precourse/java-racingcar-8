package racingcar.model;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * 라운드별 자동차 점수 기록 객체다.
 */
public class Record {
    private final Map<Car, Integer> carScore = new LinkedHashMap<>();

    private Record() {
    }

    /**
     * 기록 객체를 생성한다.
     *
     * @return 비어 있는 기록
     */
    public static Record of() {
        return new Record();
    }

    /**
     * 자동차의 누적 점수를 기록한다.
     *
     * @param car   자동차 객체
     * @param score 누적 점수
     */
    public void addScore(Car car, int score) {
        carScore.put(car, score);
    }

    /**
     * 자동차별 점수를 반환한다.
     *
     * @return 자동차와 점수 매핑
     */
    public Map<Car, Integer> getScore() {
        return this.carScore;
    }
}
