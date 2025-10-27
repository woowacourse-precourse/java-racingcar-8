package racingcar;

import racingcar.domain.Car;
import racingcar.domain.Race;
import racingcar.util.CarFactory;
import racingcar.view.InputView;
import racingcar.view.OutputView;

import java.util.List;

public class Application {
    public static void main(String[] args) {

        try {
            /** Step 1 : 자동차 입력받기 */
            String carNamesInput = InputView.readCarNames();
            List<Car> cars = CarFactory.createCars(carNamesInput);

            // Race 횟수 입력받기
            int tryCount = InputView.readTryCount();

            // Race 시작
            Race race = new Race(cars, tryCount);
            race.start();

            // 레이스 모두 완료한 후에 최종 우승자 판별 및 출력
            OutputView.printWinners(race.getWinners());

        } catch (IllegalArgumentException e) {
            System.out.println("[ERROR] " + e.getMessage());
            throw e; // 테스트용: 예외를 다시 던짐
        }
    }
}
