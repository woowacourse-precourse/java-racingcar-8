package racingcar.model;

public class Car {
    private String name;
    private int position = 0 ;

    public Car(String name) {
        if (name == null || name.trim().isEmpty() || name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름에 문제가 있어 정상적으로 자동차를 생성할 수 없습니다.");
        }
        this.name = name;
    }

    public void move() { position++; }
    public String getName() { return name; }
    public int getPosition() { return position; }
}
