package racingcar.domain;

public class Car {
    private String name;
    private Integer position;
    private Engine engine;

    public Car(String name, Engine engine) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("이름이 비어 있습니다.");
        }
        this.name = name;
        this.position = 0;
        this.engine = engine;
    }

    public void run() {
        position += engine.run();
    }

    public String getName() {
        return name;
    }

    public Integer getPosition() {
        return position;
    }
}