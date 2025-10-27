package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {
    private static final int MOVE_STANDARD = 4;
    private static final int MAX_NAME_LENGTH = 5;
    private static final int RAMDOM_MIN = 0;
    private static final int RAMDOM_MAX = 9;

    private String name;
    private int position;

    public Car(String name) {
        validationName(name);
        this.name = name;
        this.position = 0;
    }

    private void validationName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 공백");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            throw new IllegalArgumentException("자동차글자가 5글자 이상");
        }
    }

    //RAMDOM_MIN~RAMDOM_MAX 사이의 무작위 값 생성 후, MOVE_STANDARD에 부합하는지 판단 후 전진함수 오케스트레이션 시키는 함수
    public void HowMuchDoTheCarHave2Leave() {
        int randomNumber = Randoms.pickNumberInRange(RAMDOM_MIN, RAMDOM_MAX);
        if (randomNumber >= MOVE_STANDARD){
            move();
        }
    }

    //자동차 전진 함수
    private void move() {
        this.position++;
    }

    public String getName() {
        return name;
    }

    public int getPositions() {
        return position;
    }

    public String getPositionBar() {
        return "-".repeat(this.position);
    }
    /*
    * 현재 자동차가 주어진 위치(position)에 있는지 확인하는 함수
    * position : 비교할 위치
    * return : 일치여부
    */
    public boolean isAtPosition(int position) {
        return this.position == position;
    }
}
