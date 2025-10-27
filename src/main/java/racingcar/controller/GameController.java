package racingcar.controller;

import racingcar.domain.CarFactory;
import racingcar.view.IOHandler;

/**
 * 자동차 경주 게임의 전체적인 흐름을 제어하는 컨트롤러.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.27
 */
public class GameController {

    private final IOHandler ioHandler;
    private final CarFactory carFactory;

    public GameController(IOHandler ioHandler, CarFactory carFactory) {
        this.ioHandler = ioHandler;
        this.carFactory = carFactory;
    }

    public void run() {
        // TODO: 게임 로직 구현
    }
}
