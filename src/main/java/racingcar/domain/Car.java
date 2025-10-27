package racingcar.domain;

final class Car {
    private final CarName name;
    private final Position position;

    private Car(CarName name, Position position) {
        this.name = name;
        this.position = position;
    }
    static Car of(String rawName) {
        return new Car(new CarName(rawName), Position.of(0));
    }
    Car moveIf(boolean shouldMove) {
        if (!shouldMove) return this;
        return new Car(name, position.advance());
    }
    int distance() { return position.value(); }
    String name() { return name.value(); }
    String render() { return name.value() + " : " + position.dashes(); }
}

final class CarName {
    private final String value;
    CarName(String raw) {
        String s = raw.trim();
        if (s.isEmpty()) throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        if (s.length() > 5) throw new IllegalArgumentException("자동차 이름은 1-5자여야 합니다: " + s);
        this.value = s;
    }
    String value() { return value; }
}

final class Position {
    private final int value;
    private Position(int value) {
        if (value < 0) throw new IllegalArgumentException("위치는 음수일 수 없습니다.");
        this.value = value;
    }
    static Position of(int v) { return new Position(v); }
    Position advance() { return new Position(value + 1); }
    int value() { return value; }
    String dashes() { return "-".repeat(value); }
}