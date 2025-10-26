package racingcar;

import java.util.List;

import static racingcar.InputHandler.*;

public class Application {

    private static List<String> names;
    private static List<Car> cars;
    private static int attempts;

    public static void main(String[] args) {
        names = inputName();
        attempts = inputNumber();
    }
}
