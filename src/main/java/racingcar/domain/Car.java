package racingcar.domain;

import static racingcar.util.InputNameValidator.validateCarNameInput;

public class Car {

    private final String name;
    private int distance = 0;

    public Car(String name){
        validateCarNameInput(name);
        this.name = name;
    }

    public String getName(){
        return name;
    }

    public int getDistance(){
        return distance;
    }
}
