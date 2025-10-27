package racingcar.view;

import racingcar.domain.Car;
import racingcar.domain.Cars;
import java.util.List;

public class OutputView {
  public void printTitle() {
    System.out.println("\n실행 결과");
  }

  public void printRound(Cars cars) {
    for (Car c : cars.asList()) {
      System.out.println(c.name() + " : " + "-".repeat(c.position()));
    }
    System.out.println();
  }

  public void printWinners(List<String> names) {
    // 요구 포맷: "최종 우승자 : 이름1, 이름2"
    System.out.println("최종 우승자 : " + String.join(", ", names));
  }
}