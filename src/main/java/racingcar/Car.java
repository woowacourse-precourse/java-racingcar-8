package racingcar;

import java.util.Random;

public class Car {
    private String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    public void LetsGoForward() {
        Random random = new Random();
        int number = random.nextInt(10);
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

    public void printMyPosition() {
        System.out.print(this.name + " : ");
        for (int i = 0; i < this.position; i++) {
            System.out.print("-");
        }
        System.out.println();
    }
}
