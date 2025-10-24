package racingcar;

import camp.nextstep.edu.missionutils.Console;

public class View {
  public View() {
  }

  public String readCarNames() {
    System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
    return Console.readLine();
  }

  public String readTryCount() {
    System.out.println("시도할 횟수를 입력하세요.");
    return Console.readLine();
  }
}
