package racingcar;

public class Car {
    private final String name;
    private long location;

    public Car(String name) {
        validate(name);
        this.name = name;
        this.location = 0;
    }

    private void validate(String name) {
        validateBlank(name);
    }

    private void validateBlank(String name) {
        if (name.isBlank()) {
            String message = "자동차 이름은 공백으로 이루어질 수 없습니다.";
            throw new IllegalArgumentException(message);
        }
    }

    public String getName() {
        return name;
    }

    public long getLocation() {
        return location;
    }
}
