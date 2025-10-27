package racingcar.domain;


import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int MOVE_THRESHOLD = 4;
    private final String name;
    private int position = 0;

    public Car(String name) {
        this.name = name;
    }

    // 4 이상 시 개별 Car 객체가 1칸 이동하는 코드
    public void move() {
        position++;
    }

    public void randomRace() {
        if (Randoms.pickNumberInRange(0, 9) >= MOVE_THRESHOLD) {
            this.move();
        }
    }

    public int getPosition() {
        return position;
    }

    public String getName() {
        return name;
    }

    public boolean isAtPosition(int pos) {
        return this.position == pos;
    }

    @Override
    public String toString() {
        return name + " : " + "-".repeat(position);
    }
}