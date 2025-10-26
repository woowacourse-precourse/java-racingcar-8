package racingcar.view;

import java.util.List;
import racingcar.model.domain.RacingCar;

public class GameView {
    private final InputHandler inputHandler;
    private final OutputHandler outputHandler;

    public GameView() {
        this.inputHandler = new InputHandler();
        this.outputHandler = new OutputHandler();
    }

    public String getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return inputHandler.readLine();
    }

    public String getAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return inputHandler.readLine();
    }

    public void displayGameStart() {
        outputHandler.display("실행 결과");
    }

    public void displayRoundResult(List<RacingCar> carList) {
        for (RacingCar racingCar : carList) {
            outputHandler.display(racingCar.toString());
        }
        outputHandler.display("");
    }

    public void displayWinner(List<RacingCar> winners) {
        StringBuilder sb = new StringBuilder();
        sb.append("최종 우승자 : ");

        for (int i = 0; i < winners.size(); i++) {
            RacingCar racingCar = winners.get(i);
            sb.append(racingCar.getName());
            if (i != winners.size() - 1) {
                sb.append(", ");
            }
        }
        outputHandler.display(sb.toString());
    }
}
