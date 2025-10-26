package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Parsing {

    public static List<Pair<String, Integer>> parseCars(String cars) {
        Validator.isCorrectCars(cars);

        List<Pair<String, Integer>> carsList = new ArrayList<>();

        String[] carsArray = cars.split(",");

        for (String car : carsArray) {
            carsList.add(new Pair<String, Integer>(car, 0));
        }

        return carsList;
    }

    public static int parseTimes(String times) {
        Validator.isCorrectTimes(times);
        return Integer.parseInt(times);
    }

}
