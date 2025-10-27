package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

/**
 * 자동차 클래스
 * 자동차의 이름과 현재 이동 거리를 관리합니다.
 */
public class Car {
    private final String name;
    private int status;

    /**
     * 생성자
     * @param name 자동차 이름
     */
    public Car(String name) {
        this.name = name;
        this.status = 0;
    }

    /**
     * 자동차를 전진시킵니다.
     * 0~9 사이의 랜덤값을 구하고, 4 이상이면 전진합니다.
     */
    public void move() {
        int randomValue = Randoms.pickNumberInRange(0, 9);
        if (randomValue >= 4) {
            status++;
        }
    }

    /**
     * 자동차 정보를 반환합니다.
     * @return 자동차 이름
     */
    public String getName() {
        return name;
    }

    /**
     * 자동차의 현재 이동 거리를 반환합니다.
     * @return 현재 이동 거리
     */
    public int getStatus() {
        return status;
    }

    /**
     * 자동차 정보를 문자열로 반환합니다.
     * 이름 : --- (status만큼 - 반복)
     * @return 자동차 이름과 이동 거리
     */
    @Override
    public String toString() {
        return name + " : " + "-".repeat(status);
    }
}
