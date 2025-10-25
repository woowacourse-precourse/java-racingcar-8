package racingcar;

import static camp.nextstep.edu.missionutils.Randoms.pickNumberInRange;

public class Car {

    private final String name;
    private int position;
    private final MoveNumberGenerator moveNumberGenerator;

    public Car(String name, MoveNumberGenerator moveNumberGenerator) {
        this.name = name;
        this.moveNumberGenerator = moveNumberGenerator;
        this.position = 0;
    }

    public void moveIfPossible() {
        int number = moveNumberGenerator.generate();
        if (number >= 4) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
