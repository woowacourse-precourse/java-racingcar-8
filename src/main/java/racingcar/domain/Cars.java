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
        validateCommaSeparated(input);
        validateTrailingComma(input);

        return new Cars(input);
    }

    private static List<Car> createCarList(List<String> carNames) {
        validateDuplicateNames(carNames);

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

    private static void validateCommaSeparated(String input) {
        if (!input.contains(",")) {
            throw new IllegalArgumentException("자동차 이름은 쉼표로 구분해야 합니다.");
        }
    }

    private static void validateTrailingComma(String input) {
        if (!input.endsWith(",")) {
            throw new IllegalArgumentException("자동차 이름 입력은 쉼표로 끝나면 안 됩니다.");
        }
    }

    private static void validateDuplicateNames(List<String> carNames) {
        long distinct = carNames.stream().distinct().count();
        if (distinct != carNames.size()) {
            throw new IllegalArgumentException("자동차 이름이 중복됩니다.");
        }
    }
}
