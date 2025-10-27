package racingcar.domain;

public final class Car {
    private final CarName name;
    private Position pos = Position.zero();
    public Car(CarName name) { this.name = name; }
    public void advance() { this.pos = this.pos.advance(); }
    public String name() { return name.value(); }
    public int position() { return pos.value(); }
}
