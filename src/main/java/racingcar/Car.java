package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.Random;

public class Car {
    private String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    public void LetsGoForward() {
        int number = Randoms.pickNumberInRange(0,9);
        if (number >= 4) {
            increasePosition();
        }
    }

    public void increasePosition () {
        this.position += 1;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    public void printMyPosition() {
        System.out.print(this.name + " : ");
        for (int i = 0; i < this.position; i++) {
            System.out.print("-");
        }
        System.out.println();
    }
}
