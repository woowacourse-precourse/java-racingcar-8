package racingcar;

import racingcar.domain.Car;
import racingcar.domain.MoveRule;
import racingcar.domain.Race;
import racingcar.service.RacingService;
import racingcar.support.NameValidator;
import racingcar.support.OutputFormatter;
import racingcar.support.TryCountValidator;

import java.util.List;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    private final NameValidator nameValidator = new NameValidator();
    private final TryCountValidator tryCountValidator = new TryCountValidator();
    public static void main(String[] args) {
        new Application().run();
    }

    public void run() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String inputCarStr = readLine();


        System.out.println("시도할 횟수는 몇 회인가요?");
        String inputCountStr = readLine();

        List<String> carNames = nameValidator.parseAndValidate(inputCarStr);
        int tryCount = tryCountValidator.countValidate(inputCountStr);

        List<Car> cars = carNames.stream().map(Car::new).toList();
        Race race = new Race(cars);
        MoveRule rule = new MoveRule();
        RacingService service = new RacingService();
        OutputFormatter formatter = new OutputFormatter();

        service.runRounds(race, tryCount, rule, formatter);
        List<String> winners = service.decideWinner(race);
        formatter.printWinner(winners);
    }
}
