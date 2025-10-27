package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int START_LINE = 0;
    private static final int NAME_CHARACTER_LIMIT = 5;
    private final String name;
    private int location;

    private Car(String name, int location) {
        validateName(name);
        this.name = name;
        this.location = location;
    }

    public static Car from(String name) {
        return new Car(name, START_LINE);
    }

    public void moveForward() {
        location++;
    }

    public CarInfo getCarInfo(){
        return CarInfo.of(name, location);
    }

    private void validateName(String name) {
        if (name.length() > NAME_CHARACTER_LIMIT) {
            throw new IllegalArgumentException();
        }
    }

    public boolean isMove() {
        return Randoms.pickNumberInRange(0, 9) >= 4;
    }

    public void printCurrentLocation(){
        System.out.println(name + " : " + "-".repeat(location));
    }
}
