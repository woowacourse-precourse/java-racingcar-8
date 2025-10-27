package racingcar.model;

public class Car {
    private String name;
    private int position;
    private int ValidValue = 4;

    public Car(String name) {
        validateName(name);
        this.name = name;
        this.position = 0;
    }

    // 이름이 5자를 초과하면 오류를 보낸다
    private void validateName(String name) {
        if (name.length() > 5) { throw new IllegalArgumentException("이름은 5자 이하만 가능합니다."); }
    }

    // 유효값과 비교해서 그 이상이면 위치를 이동하는 함수
    public void move(int Value) {
        if (Value >= ValidValue) { position++; }
    }

    public int getPosition() { return position; }
    public String getName() { return name; }
}
