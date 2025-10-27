package racingcar.model;

// 자동차의 상태를 기록하고 움직임을 담당하는 클래스
// 속성 : 이름, 위치
// 기능 : 전진, 이름/위치 반환
public class Car {

    private String name;
    private int position = 0;

    public Car(String name) {
        if (name == null || name.trim().isEmpty() || name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름에 문제가 있어 정상적으로 자동차를 생성할 수 없습니다.");
        }
        this.name = name;
    }

    public void move() {
        position++;
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }
}
