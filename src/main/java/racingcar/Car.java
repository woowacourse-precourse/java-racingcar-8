package racingcar;

import camp.nextstep.edu.missionutils.Randoms;

public class Car {

    private final String name;
    // 전진 횟수
    private int count;

    // 생성자 - 자동차 이름을 전달받음, 전진 횟수를 초기화
    public Car(String name) {
        this.name = name;
        this.count = 0;
    }

    public String getName() {
        return name;
    }

    public int getCount() {
        return count;
    }

    // 전진 시도 메서드
    public void tryAccelerate() {
        // 무작위 값을 구하기 위한 Randoms 객체 사용
        int randomNum = Randoms.pickNumberInRange(0, 10);

        // 4 이상 나오면 전진 횟수 증가
        if (randomNum >= 4) {
            count++;
        }
    }

    // 전진 횟수를 문자열로 변환하는 메서드
    public String getCountString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append("-");
        }

        return sb.toString();
    }
}
