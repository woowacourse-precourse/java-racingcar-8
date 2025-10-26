package racingcar.parser;

import racingcar.domain.Car;

import java.util.List;

public interface Parser {
    List<Car> parse(String input);
}
