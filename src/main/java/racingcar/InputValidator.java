package racingcar;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class InputValidator {

  public void carNames(String input) throws CarNamesException {
    checkCarNamesFormat(input);
    checkDuplicatedCarNames(input);
  }

  public void tryCount(String input) throws TryCountException {
    checkTryCountFormat(input);
  }

  private void checkCarNamesFormat(String input) {
    String regex = "^[a-z]{1,5}(,[a-z]{1,5})+$";
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(input);

    if (!matcher.matches()) {
      throw new CarNamesException("잘못된 자동차 이름 형식입니다.");
    }
  }

  private void checkDuplicatedCarNames(String input) {
    List<String> splitedCarNames = Arrays.stream(input.split(",")).collect(Collectors.toList());
    Set<String> uniqueCarNames = splitedCarNames.stream().collect(Collectors.toSet());

    if (uniqueCarNames.size() != splitedCarNames.size()) {
      throw new CarNamesException("중복된 자동차 이름이 있습니다.");
    }
  }

  private void checkTryCountFormat(String input) {
    String regex = "^[1-9]$";
    Pattern pattern = Pattern.compile(regex);
    Matcher matcher = pattern.matcher(input);

    if (!matcher.matches()) {
      throw new TryCountException("잘못된 시도 횟수 형식입니다.");
    }
  }

}
