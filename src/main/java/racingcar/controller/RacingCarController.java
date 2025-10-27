package racingcar.controller;

import java.util.List;
import racingcar.controller.dto.GameResultDto;
import racingcar.model.NumberGenerator;
import racingcar.model.PlayCount;
import racingcar.model.RacingGame;
import racingcar.model.dto.GameSnapshot;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingCarController {
    private final InputView inputView;
    private final OutputView outputView;
    private final InputParser inputParser;
    private final NumberGenerator numberGenerator;

    public RacingCarController(InputView inputView, OutputView outputView, InputParser inputParser,
                               NumberGenerator numberGenerator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.inputParser = inputParser;
        this.numberGenerator = numberGenerator;
    }

    public void run() {
        String carNamesInput = inputView.readCarNames();
        String playCountInput = inputView.readPlayCount();
        inputView.close();

        List<String> carNames = inputParser.parseCarNames(carNamesInput);
        int playCount = inputParser.parsePlayCount(playCountInput);

        RacingGame game = new RacingGame(numberGenerator, carNames);
        GameSnapshot gameSnapshot = game.playRounds(new PlayCount(playCount));
        List<String> winners = game.getFirstPlaceCars();

        GameResultDto gameResultDto = new GameResultDto(gameSnapshot, winners);
        outputView.printGameResult(gameResultDto);
    }
}
