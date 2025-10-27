package racingcar.service;

import racingcar.model.Car;
import racingcar.model.Record;
import racingcar.validator.CommonValidator;
import racingcar.validator.NumberValidator;

import java.util.ArrayList;
import java.util.List;

import static racingcar.exception.RacingcarException.INVALID_ROUND_VALUE;
import static racingcar.exception.RacingcarException.NO_PARTICIPATING_CAR;

public class RacingService {

    private static final int TARGET_POINT = 4;
    private static final int GAIN_POINT = 1;

    private static final int MINIMUM_ROUND = 0;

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
}
