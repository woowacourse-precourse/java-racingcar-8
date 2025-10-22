package racingcar.validation;

import java.util.List;

public class CarNameValidator {
  private static final int MAX_CAR_NAME_LENGTH = 5;

  public void validateAll(List<String> carNames) {
    validateCarName(carNames);
    validateCarNameLength(carNames);
  }

  private void validateCarName(List<String> carNames) {
    // null 체크
    if (carNames == null || carNames.isEmpty()) {
      throw new IllegalArgumentException("자동차 목록이 비어있습니다.");
    }

    // 빈 문자열 있는지 체크
    boolean hasEmptyName = carNames.stream()
        .anyMatch(name -> name == null || name.isEmpty());

    if (hasEmptyName) {
      throw new IllegalArgumentException("자동자 이름 중 빈 문자열이 있습니다.");
    }
  }

  private void validateCarNameLength(List<String> carNames) {
    boolean hasOverFive = carNames.stream()
        .anyMatch(carName -> carName.length() > MAX_CAR_NAME_LENGTH);

    if (hasOverFive) {
      throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
    }
  }
}
