package racingcar;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.RacingCarService;
import racingcar.presentaion.OutputView;
import racingcar.utils.CarFactory;
import racingcar.utils.InputPreProcessor;

public class Application {

    public static void main(String[] args) {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String[] carNames = InputPreProcessor.processCarNames(Console.readLine());

        System.out.println("시도할 횟수는 몇 회인가요?");
        int tryCount = InputPreProcessor.processTryCount(Console.readLine());

        System.out.println("\n실행 결과");

        RacingCarService racingCarService = new RacingCarService(new OutputView());
        racingCarService.startRace(CarFactory.makeCars(carNames), tryCount);
    }
}
