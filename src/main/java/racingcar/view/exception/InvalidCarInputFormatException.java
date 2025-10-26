package racingcar.view.exception;

public class InvalidCarInputFormatException extends InputException {
  public InvalidCarInputFormatException() {
    super("자동차 이름 입력 형식이 올바르지 않습니다. (쉼표 구분 확인)");
  }
}