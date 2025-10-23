package racingcar;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class Cars {
    private final List<Car> cars;

    public Cars(String inputtedNames) {
        this.cars = new ArrayList<>();
        String[] names = inputtedNames.split(",");

        for (String name : names) {
            this.cars.add(new Car(name.trim()));
        }
    }

    public List<Car> getCars() {
        return Collections.unmodifiableList(cars);
    }
}
