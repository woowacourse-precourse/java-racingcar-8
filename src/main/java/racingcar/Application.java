package racingcar;

import java.util.List;

import static racingcar.InputHandler.*;

public class Application {
    public static void main(String[] args) {
        List<String> names = inputName();
        List<Car> cars = Car.generateCars(names);
        int attempts = inputNumber();
    }
}
