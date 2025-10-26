package racingcar.View;

import java.util.List;
import racingcar.Model.CarState;

public class ConsoleOutput {
    public void printText(String outputText) {
        System.out.print(outputText);
    }

    public void printStepResult(List<CarState> carStates) {
        for (CarState carState : carStates) {
            printCarPositionString(carState);
        }
        printText(System.lineSeparator());
    }

    private void printCarPositionString(CarState carState) {
        String message = carState.getName() + " : "
                + getPositionString(carState.getPosition())
                + System.lineSeparator();

        printText(message);
    }

    private String getPositionString(Integer position) {
        return "-".repeat(Math.max(0, position));
    }
}
