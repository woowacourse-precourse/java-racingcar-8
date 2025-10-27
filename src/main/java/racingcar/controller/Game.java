package racingcar.controller;

import java.util.List;
import racingcar.model.Car;
import racingcar.util.CarNameParser;
import racingcar.util.CarNameValidator;
import racingcar.util.TryCountValidator;
import racingcar.view.InputView;
import racingcar.view.OutputView;

/**
 * Game 클래스는 자동차 경주 게임의 전체 흐름을 관리합니다.
 * 게임 시작, 진행, 우승자 선정 등의 기능을 포함합니다.
 */
public class Game {
    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final CarNameParser carNameParser = new CarNameParser();
    private final CarNameValidator carNameValidator = new CarNameValidator();
    private final TryCountValidator tryCountValidator = new TryCountValidator();

    private List<Car> cars;
    private int tryCount;

    public void initGame() throws IllegalArgumentException {
        /**
         * 게임 초기화 로직 구현
         * - 사용자로부터 자동차 이름과 시도 횟수를 입력받고 검증
         * - 자동차 객체 생성
         * - 시도 횟수 설정
         */
        List<String> carNames = carNameParser.parse(inputView.readCarNames());
        carNameValidator.validate(carNames);
        cars = carNames.stream().map(Car::new).toList();

        String tryCountInput = inputView.readTryCount();
        tryCountValidator.validate(tryCountInput);
        tryCount = Integer.parseInt(tryCountInput);
    }

    public void startGame() {
        outputView.printGameStart();
        // 게임 진행 로직 구현
        for (int round = 0; round < tryCount; round++) {
            cars.forEach(Car::tryMove);
            outputView.printRoundResult(cars);
        }
    }

    public void getWinners() {
        int maxPosition = cars.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        outputView.printWinners(
                cars.stream().filter(car -> car.getPosition() == maxPosition)
                        .map(Car::getName)
                        .toList());
    }
}
