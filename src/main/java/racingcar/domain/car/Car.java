package racingcar.domain.car;

import racingcar.domain.name.Name;
import racingcar.domain.move.MovePolicy;

public class Car {
    private final Name name;
    private Position position;
    
    public Car(Name name, Position position) {
        this.name = name;
        this.position = position;
    }
    
    public static Car createWithInitialPosition(Name name) {
        return new Car(name, Position.initial());
    }
    
    public void move(MovePolicy movePolicy) {
        if (movePolicy.shouldMove()) {
            position = position.increase();
        }
    }
    
    public Name getName() {
        return name;
    }
    
    public Position getPosition() {
        return position;
    }
}