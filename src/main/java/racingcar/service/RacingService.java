package racingcar.service;

import racingcar.model.Car;
import racingcar.model.Record;
import racingcar.validator.CommonValidator;
import racingcar.validator.NumberValidator;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static racingcar.exception.RacingcarException.*;
import static racingcar.validator.CommonValidator.requireNonEmptyList;

/**
 * 레이싱 진행과 우승자 선별 로직을 담당한다.
 */
public class RacingService {

    private static final int TARGET_POINT = 4;
    private static final int GAIN_POINT = 1;

    private static final int MINIMUM_ROUND = 0;

    /**
     * 지정된 라운드 수만큼 경주를 실행한다.
     *
     * @param rounds 진행할 라운드 수
     * @param cars   경주에 참가할 자동차 목록
     * @return 라운드별 기록 목록
     */
    public List<Record> start(int rounds, List<Car> cars) {
        NumberValidator.requireGreaterThan(rounds, MINIMUM_ROUND, INVALID_ROUND_VALUE.getMessage());
        CommonValidator.requireNonEmptyList(cars, NO_PARTICIPATING_CAR.getMessage());

        List<Record> records = new ArrayList<>();
        Record previousRecord = null;

        for (int round = 0; round < rounds; round++) {
            Record record = runRace(previousRecord, cars);
            previousRecord = record;
            records.add(record);
        }
        return records;
    }

    /**
     * 마지막 라운드 기록을 기반으로 우승자를 추출한다.
     *
     * @param lastRecord 마지막 라운드 기록
     * @return 우승자 이름 목록
     */
    public List<String> getWinners(Record lastRecord) {
        CommonValidator.requireNonNull(lastRecord, EMPTY_RECORD.getMessage());

        int highestScore = getHighestScore(lastRecord.getScore());

        List<Car> cars = getWinnerCars(highestScore, lastRecord);
        requireNonEmptyList(cars, EMPTY_WINNER_CAR.getMessage());

        return getCarNames(cars);
    }

    private Record runRace(Record previousRecord, List<Car> cars) {
        Record record = Record.of();

        for (Car car : cars) {
            int position = car.move();

            int score = 0;
            if (position >= TARGET_POINT) {
                score += GAIN_POINT;
            }
            if (previousRecord != null) {
                score += previousRecord.getScore().get(car);
            }
            record.addScore(car, score);
        }
        return record;
    }

    private int getHighestScore(Map<Car, Integer> score) {
        int highScore = Integer.MIN_VALUE;

        for (int value : score.values()) {
            if (value <= highScore) {
                continue;
            }
            highScore = value;
        }
        return highScore;
    }

    private List<Car> getWinnerCars(int value, Record record) {
        List<Car> winner = new ArrayList<>();
        Map<Car, Integer> carScore = record.getScore();

        for (Map.Entry<Car, Integer> score : carScore.entrySet()) {
            if (score.getValue() != value) {
                continue;
            }
            winner.add(score.getKey());
        }
        return winner;
    }

    private List<String> getCarNames(List<Car> cars) {
        return cars.stream()
                .map(Car::getName)
                .toList();
    }
}
