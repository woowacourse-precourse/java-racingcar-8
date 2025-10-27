package racingcar.domain;

import java.util.List;
import racingcar.dto.FinalResponse;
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

    public FinalResponse buildFinalResponse() {
        List<String> winners = cars.stream().filter(car -> car.isSameScore(getMaxScore()))
                .map(Car::getCarName)
                .toList();
        return new FinalResponse(winners);
    }

    private int getMaxScore() {
        return cars.stream()
                .mapToInt(Car::getScore)
                .max()
                .orElseThrow(() -> new IllegalArgumentException("자동차가 없습니다"));
    }
}
