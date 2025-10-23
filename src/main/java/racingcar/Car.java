package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    String driver;
    Integer position = 0;

    public Car(String driver) {
        this.driver = driver;
    }

    public void go() {
        int result = Randoms.pickNumberInRange(0, 9);

        if (result >= 4) {
            position++;
        }
    }

    public void printStatus() {
        String dashes = "-".repeat(position);
        System.out.println(driver + " : " + dashes);
    }
}
