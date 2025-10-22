package racingcar.server.domain;

public class Car implements Movable{
    private final String name;
    private final Position position;
    public Car(String name, Position position) {
        this.name = name;
        this.position = position;
    }
    public String getName(){
        return name;
    }
    @Override
    public Position getPosition() {
        return position;
    }
    public int getPositionValue(){
        return position.getValue();
    }
}
