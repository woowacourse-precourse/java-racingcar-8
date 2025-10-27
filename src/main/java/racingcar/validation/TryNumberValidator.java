package racingcar.validation;

public class TryNumberValidator {
  private static final int MIN_TRY_NUM = 1;

  public int validateAll(String num) {
    int tryNum = validateIsNum(num);
    validateTryNumRange(tryNum);
    return tryNum;
  }

  private int validateIsNum(String num) {
    try {
      return Integer.parseInt(num);
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("시도 횟수는 숫자이어야 합니다.");
    }
  }

  private void validateTryNumRange(int num) {
    if (num < MIN_TRY_NUM) {
      throw new IllegalArgumentException("시도할 횟수는 1 이상이어야 합니다.");
    }
  }
}
