package racingcar;

import racingcar.controller.RacingController;

// 레이싱 게임을 시작하는 진입점 클래스
public class Application {
    public static void main(String[] args) {
        new RacingController().run();
    }
}
