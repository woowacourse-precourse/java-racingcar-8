package racingcar.service;

import racingcar.port.NumberPicker;
import racingcar.domain.Round;
import racingcar.domain.Car;
import racingcar.domain.Cars;
import racingcar.domain.rule.MovementRule;

import java.util.ArrayList;
import java.util.List;

public class Race {
    private final Cars cars;
    private final MovementRule movementRule;
    private final NumberPicker numberPicker;

    public Race(Cars cars, MovementRule movementRule, NumberPicker numberPicker) {
        this.cars = cars;
        this.movementRule = movementRule;
        this.numberPicker = numberPicker;
    }

    public List<List<Round>> run(int attempts) {
        List<List<Round>> rounds = new ArrayList<>();
        for (int i = 0; i < attempts; i++) {
            cars.raceOneRound(movementRule, numberPicker);
            rounds.add(getRound());
        }
        return rounds;
    }

    private List<Round> getRound() {
        List<Round> round = new ArrayList<>();
        for (Car car : cars.getCarList()) {
            round.add(new Round(car.getName(), car.getPosition()));
        }
        return round;
    }

    public List<String> getWinners(){
        return cars.getWinnerName();
    }
}
