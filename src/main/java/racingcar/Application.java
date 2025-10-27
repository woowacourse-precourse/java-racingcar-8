package racingcar;

import java.util.List;
import racingcar.application.RacingGameService;
import racingcar.application.dto.CarStatusDto;
import racingcar.application.dto.RaceResultDto;
import racingcar.domain.policy.RandomMoveStrategy;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {

    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        RacingGameService service = new RacingGameService();

        List<String> names = inputView.readCarNames();
        int rounds = inputView.readTryCount();

        RaceResultDto result = service.run(names, rounds, new RandomMoveStrategy());

        outputView.printExecutionHeader();

        for (List<CarStatusDto> round : result.roundsStatus()) {
            outputView.printRoundStatus(round);
        }

        String winnersNames = String.join(", ", result.winners());
        outputView.printWinners(winnersNames);
    }
}
