package racingcar;

import racingcar.model.Car;
import racingcar.parser.CarNameParser;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.Comparator;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();

        String carNames = inputView.readCarNames();
        Integer attempts = inputView.readAttempts();

        List<String> carNameList = CarNameParser.parse(carNames);
        List<Car> carList = carNameList.stream()
                .map(Car::new)
                .toList();

        outputView.showRacingResultTitle();
        for (int i = 0; i < attempts; i++) {
            carList.forEach(Car::forward);
            outputView.showRacingResult(carList);
        }

        // 우승자 전진 횟수 구하기
        Car winner = carList.stream()
                .max(Comparator.comparing(Car::getForwardCount))
                .orElseThrow(() -> new IllegalArgumentException("우승자가 존재하지 않습니다."));
        int maxForwardCount = winner.getForwardCount();

        // 여러 명의 우승자 판별
        List<String> winnerList = carList.stream()
                .filter(car -> car.getForwardCount().equals(maxForwardCount))
                .map(Car::getName)
                .toList();

        outputView.showRacingWinner(winnerList);
    }
}
