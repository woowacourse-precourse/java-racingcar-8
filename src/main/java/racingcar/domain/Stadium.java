package racingcar.domain;

import java.util.ArrayList;
import java.util.List;

public class Stadium {
    private List<Car> cars = new ArrayList<>();
    private int tryCount;

    private static Stadium instance;

    private Stadium() {
    }

    public static Stadium getInstance() {
        if(instance == null){
            instance = new Stadium();
        }
        return instance;
    }

    public List<Car> getCars() {
        return cars;
    }

    public void addCar(Car car) {
        cars.add(car);
    }

    public int getTryCount() {
        return tryCount;
    }

    public void setTryCount(int tryCount) {
        this.tryCount = tryCount;
    }
}
