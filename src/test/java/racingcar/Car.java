package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private String name;
    private int dist;

    private Car(){};
    public Car(String carName) {
        name = carName;
        dist = 0;
    }

    public String getName() {
        return name;
    }

    public void goForward() {
        int randomNumber = Randoms.pickNumberInRange(0, 9);

        if (randomNumber >= 4)
            dist += 1;
    }
}
