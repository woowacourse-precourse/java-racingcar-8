package domain;

import camp.nextstep.edu.missionutils.Randoms;
import validator.CarValidator;

public class Car {

    private String name;
    private int moveCount;

    public Car(String name, int moveCount) {
        CarValidator.checkNameLength(name);
        
        this.name = name;
        this.moveCount = moveCount;
    }

    public void move() {
        int randomNumber = Randoms.pickNumberInRange(0, 9);
        if (randomNumber >= 4) {
            this.moveCount++;
        }
    }

    public String getName() {
        return name;
    }

    public int getMoveCount() {
        return moveCount;
    }
}
