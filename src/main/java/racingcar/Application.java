package racingcar;

import racingcar.controller.RacingGameController;

public class Application {
    public static void main(String[] args) {
        try {
            RacingGameController racingGameController = new RacingGameController();
            racingGameController.run();
        } catch (IllegalArgumentException e) {
            // 요구사항: IllegalArgumentException 발생 시 메시지 출력 후 종료
            System.out.println(e.getMessage());
            // 테스트를 위해 예외를 다시 던짐
            throw e;
        }
    }
}