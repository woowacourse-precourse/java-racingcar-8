package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

public class Application {
    public static void main(String[] args) {

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line= Console.readLine().trim();
        String[] names = line.split(","); // 자동차 이름들

        if (line.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름 입력이 비어있습니다.");
        }

        // 쉼표 기준으로 나누기
        String[] carNames = line.split(",");
        for (int i = 0; i < carNames.length; i++) {
            carNames[i] = carNames[i].trim();
            validateName(carNames[i]); // 이름별 유효성 검사
        }

        System.out.println("시도할 횟수는 몇 회인가요?");
        String strNum = Console.readLine().trim();
        int num = toInt(strNum); // 에러체크 함수



    }

    // 차량들 이름 유효성 검증 함수
    private static void validateName(String name) {
        if (name.isEmpty())
            throw new IllegalArgumentException("자동차 이름 중 빈 이름이 있습니다.");
        if (name.length() > 5)
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 허용됩니다: " + name);
    }

    // 이동 횟수 입력값 유효성 검증 함수
    private static int toInt(String strNum) {
        int num;
        try {
            num = Integer.parseInt(strNum);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 정수여야 합니다.");
        }
        if (num <= 0) throw new IllegalArgumentException("시도 횟수는 1 이상의 정수여야 합니다.");
        return num;
    }
}
