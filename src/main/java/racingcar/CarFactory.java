package racingcar;

import java.util.ArrayList;
import java.util.List;

public class CarFactory {

    public List<Car> makeCarList(String nameSeq) {
        String[] names = StringUtils.split(nameSeq, ",");
        return makeCars(names);
    }

    private List<Car> makeCars(String[] names) {
        List<Car> cars = new ArrayList<>();
        for (String name : names) {
            cars.add(new Car(name));
        }
        return cars;
    }
}
