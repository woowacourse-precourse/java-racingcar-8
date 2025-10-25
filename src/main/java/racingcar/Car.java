package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    private String name = "";
    private int position;

    public Car(String name) {
        nameValidation(name);
        this.name = name;
        this.position = 0;
    }

    private static void nameValidation(String name) {
        if(name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하이어야 합니다.");
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void move() {
        if(Randoms.pickNumberInRange(0, 9) >= 4) {
            position++;
        }
    }
}
