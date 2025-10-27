package racingcar.domain;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;
import static racingcar.constants.ErrorMessage.CAR_NAME_INVALID_CHARACTERS;
import static racingcar.constants.ErrorMessage.CAR_NAME_TOO_LONG;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Car {
    private static final Pattern CAR_NAME_PATTERN = Pattern.compile("[a-zA-Z]+");

    private final String name;
    private int position;

    public Car(String name) {
        validateName(name);
        this.name = name;
        this.position = 0;
    }

    private static void validateName(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException(CAR_NAME_TOO_LONG.getMessage());
        }

        Matcher matcher = CAR_NAME_PATTERN.matcher(name);
        if (!matcher.matches()) {
            throw new IllegalArgumentException(CAR_NAME_INVALID_CHARACTERS.getMessage());
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void drive() {
        if (pickNumberInRange(0, 9) >= 4) {
            this.position += 1;
        }
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(position);
    }
}
