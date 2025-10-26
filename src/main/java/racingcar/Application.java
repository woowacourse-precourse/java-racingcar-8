package racingcar;

import racingcar.controller.RacingController;

/**
 * 애플리케이션의 메인 클래스입니다.
 */
public class Application {
    public static void main(String[] args) {
        RacingController racingController = new RacingController();
        racingController.run();
    }
}
