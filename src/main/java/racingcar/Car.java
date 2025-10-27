package racingcar;

final class Car {
    private final String name;
    private int position = 0;

    private Car(String name) {
        this.name = name;
    }

    public static Car of(String name) {
        Validator.validateNamesList(java.util.List.of(name));
        return new Car(name);
    }

    public void tryMove(int rnd) {
        if (rnd >= 4) position++;
    }

    public String name() { return name; }

    public int position() { return position; }
}
