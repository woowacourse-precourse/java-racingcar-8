package racingcar.domain.car;

import racingcar.domain.name.Name;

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
    
    public Name getName() {
        return name;
    }
    
    public Position getPosition() {
        return position;
    }
}