package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Utils {

    public static List<Car> makeCarList(String nameSeq){
        String[] names = nameSeq.split(",");
        return makeCars(names);
    }

    private static List<Car> makeCars(String[] names){
        List<Car> cars = new ArrayList<>();
        for(String name : names){
            cars.add(new Car(name));
        }
        return cars;
    }
}
