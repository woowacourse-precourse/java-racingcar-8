package racingcar;

import java.util.Random;

public class Car {

    private final String name;
    // 전진 횟수를 "---" 형식으로 기록하기 위함.
    private String count;

    // 생성자 - 자동차 이름을 전달받음, 전진 횟수를 빈 문자열로 초기화
    public Car(String name) {
        this.name = name;
        this.count = "";
    }

    public String getName() {
        return name;
    }

    public String getCount() {
        return count;
    }

    // 전진 시도 메서드
    public void tryAccelerate() {
        // 무작위 값을 구하기 위한 Random 객체 사용
        Random random = new Random();
        int randomNum = random.nextInt(10);

        // 4 이상 나오면 전진 횟수에 "-" 추가
        if (randomNum >= 4) {
            count += "-";
        }
    }
}
