package racingcar.view;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.Car;
import racingcar.domain.Cars;

public class MessageFormatter {
    private static final String POSITION_MARKER = "-";
    private static final String NAME_POSITION_SEPARATOR = " : ";
    private static final String WINNER_SEPARATOR = ", ";

    public static List<String> carsForm(Cars cars) {
        List<String> messages = new ArrayList<>();
        for (Car car : cars.asList()) {
            String message = carForm(car);
            messages.add(message);
        }

        return List.copyOf(messages);
    }

    private static String carForm(Car car) {
        StringBuilder message = new StringBuilder();
        message.append(car.getName());
        message.append(NAME_POSITION_SEPARATOR);
        message.repeat(POSITION_MARKER, car.getLocation());

        return message.toString();
    }


    public static String winnerForm(Cars winnerCars) {
        return winnerCars.asList().stream()
                .map(Car::getName)
                .collect(Collectors.joining(WINNER_SEPARATOR));
    }
}
