package racingcar.controller;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import racingcar.domain.Player;
import racingcar.service.RacingCarService;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class RacingCarController {
    private final InputView inputView;
    private final OutputView outputView;

    public RacingCarController() {
        this.inputView = new InputView();
        this.outputView = new OutputView();
    }

    public void run() {
        List<String> carNames = readCarNames();
        int tryCount = readTryCount();

        RacingCarService racingCarService = new RacingCarService(carNames);

        outputView.writeResultMessage();
        for (int i = 0; i < tryCount; i++) {
            List<Player> players = racingCarService.playRound();
            outputView.writeRoundResult(players);
        }

        List<String> winners = racingCarService.getWinners();
        outputView.writeWinners(winners);
    }

    private List<String> readCarNames() {
        String input = inputView.readPlayers();
        List<String> carNames = Arrays.stream(input.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
        validateCarNames(carNames);
        return carNames;
    }

    private void validateCarNames(List<String> carNames) {
        if (carNames.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해주세요.");
        }
        for (String name : carNames) {
            if (name.isEmpty()) {
                throw new IllegalArgumentException("자동차 이름은 빈 값일 수 없습니다.");
            }
        }
    }

    private int readTryCount() {
        String input = inputView.readRounds();
        return validateAndParseNumber(input);
    }

    private int validateAndParseNumber(String input) {
        try {
            int number = Integer.parseInt(input);
            if (number <= 0) {
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자를 입력해주세요.");
        }
    }
}
