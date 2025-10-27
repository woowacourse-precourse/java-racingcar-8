package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.util.Validators;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Race {
    private final List<Car> cars;

    public Race(List<String> names) {
        Validators.validateNamesList(names);
        List<Car> list = new ArrayList<>();
        for (String n : names) {
            list.add(new Car(n));
        }
        this.cars = Collections.unmodifiableList(list);
    }

    public void playOneRound() {
        for (Car c : cars) {
            int n = Randoms.pickNumberInRange(0, 9);
            if (n >= 4) {
                c.forward();
            }
        }
    }

    public List<Car> getCars() {
        return cars;
    }

    public List<String> findWinners() {
        int max = 0;
        for (Car c : cars) {
            if (c.getPosition() > max) {
                max = c.getPosition();
            }
        }
        List<String> winners = new ArrayList<>();
        for (Car c : cars) {
            if (c.getPosition() == max) {
                winners.add(c.getName());
            }
        }
        return winners;
    }
}
