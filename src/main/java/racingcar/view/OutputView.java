package racingcar.view;

import racingcar.model.Car;

import java.util.List;

public class OutputView {
    private static final String POSITION_MARK = "-";

    public void outputResult() {
        System.out.println("\n실행 결과");
    }

    public void outputOneRound(List<Car> cars) {
        for (Car car : cars) {
            System.out.print(car.getName() + " : ");
            outputPosition(car.getPosition());
        }
        System.out.println();
    }

    private void outputPosition(int position) {
        for (int i = 0; i < position; i++) {
            System.out.print(POSITION_MARK);
        }
        System.out.println();
    }

    public void outputWinners(List<String> winnerNames) {
        System.out.print("최종 우승자 : ");
        System.out.println(String.join(", ", winnerNames));
    }
}
