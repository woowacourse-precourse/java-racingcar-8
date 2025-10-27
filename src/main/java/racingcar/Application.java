package racingcar;

import racingcar.controller.RacingController;

/**
 * 자동차 경주 게임의 메인 애플리케이션 클래스
 * 프로그램의 진입점을 담당한다.
 */
public class Application {
    public static void main(String[] args) {
        RacingController racingController = new RacingController();
        racingController.startGame();
    }
}
