package racingcar.view;

import racingcar.domain.Racing;

import java.util.List;

public class OutputView {

    public void printResultTitle() {
        System.out.println("\n실행결과");
    }

    public void printRacing(Racing racing) {
        racing.getCars().forEach(car -> System.out.println(car.getStatus()));
        System.out.println();
    }

    public void printWinner(List<String> winners) {
        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    public void printError(String message) {
        System.out.println("입력 오류 : " + message);
    }
 }
