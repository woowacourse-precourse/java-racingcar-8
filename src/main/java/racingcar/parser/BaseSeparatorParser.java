package racingcar.parser;

import racingcar.domain.Delimiter;
import racingcar.domain.Car;

import java.util.Arrays;
import java.util.List;
import java.util.regex.Pattern;

public class BaseSeparatorParser implements Parser {

    private final Delimiter delimiter;

    public BaseSeparatorParser(Delimiter delimiter) {
        this.delimiter = delimiter;
    }

    @Override
    public List<Car> parse(String input) {
        return Arrays.stream(input.split(Pattern.quote(delimiter.getValue())))
                .map(String::trim)
                .map(Car::of)
                .toList();
    }
}
