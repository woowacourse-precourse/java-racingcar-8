package racingcar;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. 이름 입력 (쉼표 기준으로 분리)
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputNames = sc.nextLine(); // 전체 라인 입력

        // 2. 횟수 입력
        System.out.println("시도할 횟수는 몇 회인가요?");
        String line = sc.nextLine();
        int rounds;

        try {
            rounds = Integer.parseInt(line.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 1 이상의 정수를 입력해야 합니다.");
        }

        if (rounds < 1) {
            throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
        }

        new RacingLogic().run(inputNames, rounds);

        sc.close();

    }
}
