package racingcar.view;

import racingcar.dto.CarStatus;
import racingcar.dto.RoundResult;
import racingcar.dto.WinnerResult;

public class OutputView {
    private static final String POSITION_MARKER = "-";
    private static final String FINAL_WINNER_MESSAGE = "최종 우승자 : ";
    private static final String CAR_STATUS_DELIMITER = " : ";

    public void printRoundResult(RoundResult roundResult) {
        roundResult.carStatuses().forEach(carStatus -> {
            String formattedLine = formatCarStatus(carStatus);
            System.out.println(formattedLine);
        });
        System.out.println();
    }

    public void printWinners(WinnerResult winnerResult) {
        String formattedWinners = formatWinners(winnerResult);
        System.out.println(formattedWinners);
    }

    private String formatCarStatus(CarStatus carStatus) {
        String positionMarker = formatPosition(carStatus.position());
        return carStatus.name() + CAR_STATUS_DELIMITER + positionMarker;
    }

    private String formatPosition(int position) {
        return POSITION_MARKER.repeat(position);
    }

    private String formatWinners(WinnerResult winnerResult) {
        String winners = String.join(", ", winnerResult.winners());
        return FINAL_WINNER_MESSAGE + winners;
    }
}

