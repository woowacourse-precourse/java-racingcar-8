package racingcar.view;

import racingcar.domain.Cars;

public class OutputView {

    public void printInputNameMessage() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    }

    public void printInputRoundMessage() {
        System.out.println("시도할 횟수는 몇 회인가요?");
    }

    public void printOutputResultMessage() {
        System.out.println("\n실행 결과");
    }

    public void printCarsState(Cars cars) {
        System.out.println(cars.toStates() + "\n");
    }

    public void printWinners(Cars winners) {
        System.out.println("최종 우승자 : " + winners.toNames());
    }

}
