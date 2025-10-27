package racingcar;

import camp.nextstep.edu.missionutils.Console;

import java.util.Arrays;
import java.util.List;

public class Application {

  public static void main(String[] args) {
    String carNamesInput = Console.readLine();
  }

  static List<String> parseNames(String input) {
    if (input == null || input.isBlank()) {
      throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
    }

  }
}