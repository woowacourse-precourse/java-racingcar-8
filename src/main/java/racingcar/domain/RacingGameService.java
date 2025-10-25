package racingcar.domain;

import java.util.List;
import java.util.stream.Collectors;

public class RacingGameService {
    public void createGame(String namesInput, int count) {
        List<String> names = NameParser.parseNames(namesInput);

        List<Car> cars = names.stream()
                .map(Car::new).toList();
    }
}
