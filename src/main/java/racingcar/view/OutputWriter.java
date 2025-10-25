package racingcar.view;

import static racingcar.message.ViewMessage.*;

public class OutputWriter {

    public void printCarNameInputMessage() {
        System.out.println(CAR_NAME_REQUEST_MESSAGE.getMessage());
    }

    public void printTryCountInputMessage() {
        System.out.println(ROUND_COUNT_REQUEST_MESSAGE.getMessage());
    }

    public void printProcessMessage() {
        System.out.println(PROCESS_MESSAGE.getMessage());
    }

    public void printRoundResult(String roundResult) {
        System.out.println(ROUND_RESULT_MESSAGE.getMessage(roundResult));
    }

    public void printWinners(String winners) {
        System.out.println(GAME_RESULT_MESSAGE.getMessage(winners));
    }

}

