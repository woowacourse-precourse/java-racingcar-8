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

    public int getDist() {
        return dist;
    }

    public void goForward(int randomNumber) {
        if (randomNumber >= 4)
            dist += 1;
    }

    public Car copyCar(){
        var newCar = new Car(name);
        newCar.dist = dist;
        return newCar;
    }

    public String statusString() {
        return name + " : " + "-".repeat(dist);
    }
}
