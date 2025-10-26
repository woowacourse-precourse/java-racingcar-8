package racingcar.domain;

import racingcar.validator.Validator;

public class Car {
    private final String name;
    private int distance;

    public Car(String name) {
        Validator.validateName(name);
        this.name = name;
    }

    public void move(int randomNumber) {
        if(randomNumber>=4) distance++;
    }

    public String getName(){
        return name;
    }

    public int getDistance(){
        return distance;
    }

    public String getProgress(){
        return "-".repeat(distance);
    }
}
