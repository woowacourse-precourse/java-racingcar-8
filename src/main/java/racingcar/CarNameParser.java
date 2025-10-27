package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CarNameParser {

    public List<String> parse(String input) {
        validateInput(input);
        String[] names = input.split(",");
        return parseNames(names);
    }

    private void validateInput(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 빈 값일 수 없습니다.");
        }
    }

    private List<String> parseNames(String[] names) {
        List<String> carNames = new ArrayList<>();
        for (String name : names) {
            carNames.add(name.trim());
        }
        return carNames;
    }
}
