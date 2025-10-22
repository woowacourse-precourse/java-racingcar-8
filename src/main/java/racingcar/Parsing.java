package racingcar;

import java.util.ArrayList;
import java.util.List;

public class Parsing {

    public static List<Pair<String, String>> parseCars(String cars) {
        Validator.isCorrectInput(cars);

        List<Pair<String, String>> carsList = new ArrayList<>();

        String[] carsArray = cars.split(",");

        for (String car : carsArray) {
            carsList.add(new Pair<String, String>(car, ""));
        }

        return carsList;
    }

    public static int parseTimes(String times) {
        Validator.isCorrectInput(times);
        return Integer.parseInt(times);
    }
    
}
