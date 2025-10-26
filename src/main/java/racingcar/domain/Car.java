package racingcar.domain;

import racingcar.util.RandomGenerator;

import static racingcar.util.InputNameValidator.validateCarNameInput;

public class Car {

    private final String name;
    private int distance = 0;

    public Car(String name){
        validateCarNameInput(name);
        this.name = name;
    }

    public void move() {
        int number = RandomGenerator.generate();
    }

    public String getName(){
        return name;
    }

    public int getDistance(){
        return distance;
    }
}
