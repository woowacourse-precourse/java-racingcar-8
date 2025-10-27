package racingcar.view;

import racingcar.model.Car;

public class LineFormatter {
    public static String one(Car car){
        return car.name() + " : "+"-".repeat(car.position());
    }
}
