package racingcar;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class Cars {
    private static final String NAME_SPLIT = ",";

    private final List<Car> values;

    private Cars(List<Car> values) {
        this.values = values;
    }

    public static Cars from(String raw) {
        if (raw == null) {
            throw new IllegalArgumentException("[ERROR] 이름 입력이 null 입니다.");
        }
        String trimmed = raw.trim();
        if (trimmed.isEmpty()) {
            throw new IllegalArgumentException("[ERROR] 하나 이상의 이름을 입력해야 합니다.");
        }

        String[] tokens = trimmed.split(NAME_SPLIT);
        List<Car> cars = new ArrayList<>();
        for (String token : tokens) {
            String name = token.trim();
            cars.add(Car.of(name));
        }
        return new Cars(cars);
    }

    public List<Car> asList() {
        return Collections.unmodifiableList(values);
    }

    public String winnerNamesCsv() {
        int max = maxPosition();
        List<String> names = new ArrayList<>();
        for(Car car : values){
            if(car.position() == max)
            names.add(car.name());
        }
        return String.join(", ", names);
    }

    private int maxPosition(){
        if(values.isEmpty()){
            return 0;
        }
        return Collections.max(values, Comparator.comparingInt(Car::position)).position();
    }
}


