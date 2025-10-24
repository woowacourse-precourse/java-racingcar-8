package racingcar;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputValidator {

  public void carNames(String input) throws CarNamesException {
    String regex = "^[a-z]{1,5}(,[a-z]{1,5})+$";
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(input);

    if (!matcher.matches()) {
      throw new CarNamesException("잘못된 자동차 이름 형식입니다.");
    }
  }

  public void tryCount(String input) throws TryCountException {
    String regex = "^[1-9]$";
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(input);

    if (!matcher.matches()) {
      throw new TryCountException("잘못된 시도 횟수 형식입니다.");
    }
  }
}
