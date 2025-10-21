package racingcar.interfaces.adapter.outbound;

public class OutputView {
    public void racingCarNamePrompt() {
        System.out.println(OutputMessages.RACING_CAR_NAME_PROMPT.getMessage());
    }
    public void racingCarMovePrompt() {
        System.out.println(OutputMessages.RACING_CAR_MOVE_PROMPT.getMessage());
    }

}
