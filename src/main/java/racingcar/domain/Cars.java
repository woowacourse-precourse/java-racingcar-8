package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.List;

public class Cars {
    List<Car> cars;

    public Cars(List<Car> cars) {
        this.cars = cars;
    }

    public  void raceOnce() {
        for (Car car : cars) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            car.move(randomNumber);
        }
    }

    public void repeatRace(int count) {
        for (int i = 0; i < count; i++) {
            raceOnce();
        }
    }

    public List<Car> list() {
        return cars;
    }
}
