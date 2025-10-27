package racingcar.view;

import racingcar.controller.dto.GameResultDto;
import racingcar.model.dto.CarSnapshot;
import racingcar.model.dto.RoundSnapshot;

public class OutputView {

    public void printGameResult(GameResultDto gameResultDto) {
        StringBuffer sb = new StringBuffer();
        appendResultHeader(sb);
        appendAllRounds(sb, gameResultDto);
        appendWinners(sb, gameResultDto);
        System.out.print(sb);
    }

    private void appendResultHeader(StringBuffer sb) {
        sb.append("\n");
        sb.append("실행 결과\n");
    }

    private void appendAllRounds(StringBuffer sb, GameResultDto gameResultDto) {
        for (RoundSnapshot roundSnapshot : gameResultDto.gameSnapshot().roundSnapshots()) {
            appendRoundResult(sb, roundSnapshot);
        }
    }

    private void appendRoundResult(StringBuffer sb, RoundSnapshot roundSnapshot) {
        for (CarSnapshot carSnapshot : roundSnapshot.carSnapshots()) {
            String position = "-".repeat(carSnapshot.position().intValue());
            sb.append(carSnapshot.name()).append(" : ").append(position).append("\n");
        }
        sb.append("\n");
    }

    private void appendWinners(StringBuffer sb, GameResultDto gameResultDto) {
        sb.append("최종 우승자 : ").append(String.join(", ", gameResultDto.winners())).append("\n");
    }
}