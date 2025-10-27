package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

/**
 * 자동차를 나타내는 도메인 클래스
 * 자동차의 이름과 위치를 관리하며, 전진 조건을 판단한다.
 */
public class Car {
    private static final int MOVE_THRESHOLD = 4;
    private static final int MIN_RANDOM = 0;
    private static final int MAX_RANDOM = 9;
    
    private final String name;
    private int position;
    
    public Car(String name) {
        this.name = name;
        this.position = 0;
    }
    
    /**
     * 자동차가 전진할지 판단하고 전진한다.
     * 0-9 사이의 랜덤 값이 4 이상일 때 전진한다.
     */
    public void tryMove() {
        int randomNumber = Randoms.pickNumberInRange(MIN_RANDOM, MAX_RANDOM);
        if (randomNumber >= MOVE_THRESHOLD) {
            position++;
        }
    }

    /**
     * 자동차의 이름과 위치를 포맷팅된 문자열로 반환한다.
     * @return "이름 : ---" 형식의 문자열
     */
    public String formatPosition() {
        return name + " : " + "-".repeat(position);
    }

    /**
     * 현재 위치가 주어진 위치와 같은지 확인한다.
     * @param targetPosition 비교할 위치
     * @return 위치가 같으면 true, 다르면 false
     */
    public boolean isAtPosition(int targetPosition) {
        return position == targetPosition;
    }

    /**
     * 현재 위치를 반환한다. (우승자 결정을 위해 필요)
     * @return 현재 위치
     */
    public int currentPosition() {
        return position;
    }
}
