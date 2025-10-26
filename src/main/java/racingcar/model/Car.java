package racingcar.model;

import racingcar.policy.MovePolicy;

public class Car {
    private final String name;
    private int position = 0;

    public Car(String name) {this.name = name;}

    public void moveIf(int number, MovePolicy policy){
        if(!policy.movable(number)) return;
        position++;
    }

    public String name() {return name;}
    public int position() {return position;}


}
