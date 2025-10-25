package racingcar;

import racingcar.domain.Car;
import racingcar.input.* ;
import racingcar.service.CarFactory;
import racingcar.service.RacingGame;
import racingcar.service.WinnerFinder;

import java.util.List;

public class Application {

    private final InputReader inputReader;
    private final InputValidator inputValidator;

    public Application(InputReader inputReader, InputValidator inputValidator) {
        this.inputReader = inputReader;
        this.inputValidator = inputValidator;
    }

    public static void main(String[] args) {
        Application app = new Application(
                new InputReader(),
                new InputValidator()
        );
        app.run();
    }

    public void run() {
        try {
            // 입력 받기
            String namesInput = inputReader.readCarNames();
            String tryCountInput = inputReader.readTryCount();

            // 검증 및 파싱 처리
            ParsedInput parsedInput = inputValidator.validate(namesInput, tryCountInput);

            // 자동차 생성
            CarFactory carFactory = new CarFactory();
            List<Car> cars = carFactory.createCars(parsedInput.getCarNames());

            // 경주 실행
            RacingGame racingGame = new RacingGame();
            racingGame.play(cars, parsedInput.getTryCount());

            // 우승자 판별
            WinnerFinder winnerFinder = new WinnerFinder();
            List<String> winners = winnerFinder.findWinners(cars);

            System.out.println("최종 우승자 : " + String.join(", ", winners));
            
        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
            throw e;
        }
    }
}
