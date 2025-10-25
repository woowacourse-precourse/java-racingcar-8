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
     * 자동차의 현재 위치를 대시로 표현한 문자열을 반환한다.
     * @return 위치에 따른 대시 문자열 (예: "---")
     */
    public String getPositionString() {
        return "-".repeat(position);
    }
    
    /**
     * 자동차의 이름을 반환한다.
     * @return 자동차 이름
     */
    public String getName() {
        return name;
    }
    
    /**
     * 자동차의 현재 위치를 반환한다.
     * @return 현재 위치
     */
    public int getPosition() {
        return position;
    }
}
