package racingcar.domain;

public class Car {
    private static final int MOVE_THRESHOLD = 4;

    private final String name;
    private int position;

    private Car(String name) {
        this.name = name;
    }

    // 정적 팩토리 메서드: of() 단일 객체 생성
    public static Car of(String name) {
        return new Car(name);
    }

    // 난수 4 이상이면 position 증가하는 메소드
    public void moveIfPickIsMovable(int pick) {
        if (pick >= MOVE_THRESHOLD) {
            position++;
        }
    }

    public String getName() {
        return name;
    }

    public int getPosition() {
        return position;
    }

    // 실행 결과 ex) 'pobi: ---' 형식으로 반환하는 메서드
    public String snapshot() {
        return name + " : " + "-".repeat(position);
    }
}
