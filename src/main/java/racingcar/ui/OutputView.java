package racingcar.ui;

import java.util.List;
import racingcar.dto.CarStatusDto;

public class OutputView {
    private static final String ROUND_HEADER_PROMPT = "\n실행 결과";
    private static final String WINNER_PROMPT_PREFIX = "최종 우승자 : ";
    private static final String WINNER_PROMPT_DELIMITER = ", ";


    public OutputView() {
    }

    public void printRoundHeader() {
        System.out.println(ROUND_HEADER_PROMPT);
    }

    public void printRoundResult(List<CarStatusDto> carStatusDtoList) {
        carStatusDtoList.forEach(carStatus -> {
            System.out.println(carStatus.toString());
        });
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        System.out.println(WINNER_PROMPT_PREFIX + String.join(WINNER_PROMPT_DELIMITER, winners));
    }
}
