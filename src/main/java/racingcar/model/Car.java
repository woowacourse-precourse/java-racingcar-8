package racingcar.model;

public class Car {

    private static final String INVALID_CAR_NAME_LENGTH = "자동차 이름은 1~5자여야 합니다.";
    private static final String INVALID_CAR_NAME_NULL = "자동차 이름은 null일 수 없습니다.";

    private final String name;
    private int position;

    private Car(String name) {
        validationNameFormat(name);
        this.name = name;
    }

    public static Car of(String name) {
        return new Car(name);
    }

    public void move(RandomNumber randomNumber) {
        if (randomNumber.canMove()) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    private static void validationNameFormat(String name) {
        if (name == null) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_NULL);
        }
        String n = name.trim();
        if (n.length() > 5 || n.isEmpty()) {
            throw new IllegalArgumentException(INVALID_CAR_NAME_LENGTH);
        }
    }

}
