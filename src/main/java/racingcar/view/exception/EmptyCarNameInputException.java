package racingcar.view.exception;

public class EmptyCarNameInputException extends InputException {
  public EmptyCarNameInputException() {
    super("자동차 이름들 중 공백인 이름이 있습니다.");
  }
}