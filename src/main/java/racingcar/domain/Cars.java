package racingcar.domain;

import java.util.List;
import racingcar.dto.RoundResponse;
import racingcar.dto.RoundResponses;
import racingcar.parser.Parser;

public class Cars {
    private final List<Car> cars;

    private Cars(String input) {
        List<String> carNames = Parser.parse(input);
        this.cars = createCarList(carNames);
    }

    public static Cars create(String input) {
        return new Cars(input);
    }

    private static List<Car> createCarList(List<String> carNames) {
        return carNames.stream()
                .map(Car::create).toList();

    }

    public void playOneRound() {
        for (Car car : cars) {
            car.move();
        }
    }

    public RoundResponses buildRoundResponses() {
        List<RoundResponse> roundResponses = cars.stream()
                .map(Car::generateResponse)
                .toList();
        return new RoundResponses(roundResponses);
    }
}
