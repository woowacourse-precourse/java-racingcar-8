package racingcar;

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
