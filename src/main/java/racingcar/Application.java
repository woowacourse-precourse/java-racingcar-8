package racingcar;

import racingcar.controller.GameController;
import racingcar.domain.CarFactory;
import racingcar.domain.impl.StandardCarFactory;
import racingcar.view.IOHandler;
import racingcar.view.impl.ConsoleIOHandler;

public class Application {
    public static void main(String[] args) {
        // 의존성 조립
        IOHandler ioHandler = new ConsoleIOHandler();
        CarFactory carFactory = new StandardCarFactory(5); // 이름 길이 제한 5
        GameController gameController = new GameController(ioHandler, carFactory);

        // 애플리케이션 실행
        gameController.run();
    }
}
