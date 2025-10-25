package racingcar;

import java.util.List;
import java.util.regex.Pattern;

public class Parser {
    public static List<Car> carNameParser(String input) {
        return Pattern.compile(",")
                .splitAsStream(input)
                .peek(name -> {
                    if (name.length() > 5) {
                        throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
                    }
                    if (name.isBlank()) {
                        throw new IllegalArgumentException("잘못된 입력입니다.");
                    }
                })
                .map(name -> new Car(name, 0))
                .toList();
    }

    public static int numberParser(String input) {
        int number = 0;
        try {
            number = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력 가능합니다.");
        } catch (Exception e) {
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }
        return number;
    }
}
