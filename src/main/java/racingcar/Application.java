package racingcar;

import racingcar.service.Race;
import racingcar.utils.Parser;
import racingcar.view.InputView;
import racingcar.view.OutputView;


public class Application {
    public static void main(String[] args) {
        String carInput = InputView.read("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String roundInput = InputView.read("시도할 횟수는 몇 회인가요?");

        String[] carNames = Parser.parseCarNames(carInput);
        Race race = new Race(carNames);
        race.play(Integer.parseInt(roundInput));
    }
}
