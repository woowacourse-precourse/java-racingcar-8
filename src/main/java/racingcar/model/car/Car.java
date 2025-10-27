package racingcar.model.car;

import org.junit.platform.commons.util.StringUtils;

public class Car {
    private static final int MAX_NAME_LENGTH = 5;

    private final String name;
    private int forwardDistance = 0;

    private Car(String name) {
        this.name = name;
    }

    public static Car from(String name) {
        validateName(name);

        return new Car(name);
    }

    private static void validateName(String name) {
        if (StringUtils.isBlank(name)) {
            throw new IllegalArgumentException("차 이름은 비어있을 수 없습니다.");
        }

        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("차 이름은 " + MAX_NAME_LENGTH + "보다 길 수 없습니다.");
        }
    }

    public void forward() {
        forwardDistance++;
    }

    public String getName() {
        return name;
    }

    public int getForwardDistance() {
        return forwardDistance;
    }
}
