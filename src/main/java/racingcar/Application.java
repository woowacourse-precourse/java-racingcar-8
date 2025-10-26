package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");

        // 사용자로부터 자동차 이름들을 쉼표로 구분하여 입력받기
        String carNames = Console.readLine().trim();
        String[] carNameArray = carNames.split(",");

        // 사용자로부터 시도 횟수 입력받기
        System.out.println("시도할 횟수는 몇 회인가요?");
        int attemptCount = Integer.parseInt(Console.readLine());
    }
}