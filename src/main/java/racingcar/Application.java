package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {

        try {
            // 입력 처리
            InputReader inputReader = new InputReader();
            String carNames = inputReader.inputCarNames();
            int raceCount = inputReader.inputIntervalCount();

            // 객체 생성
            Racing racingGame = new Racing(carNames, raceCount);
            racingGame.start();

        } catch (IllegalArgumentException e) {

            System.out.println("[ERROR] " + e.getMessage());

        } finally {
            Console.close();
        }
    }
}