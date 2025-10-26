package racingcar.view.exception;

public class InvalidRoundNumberInputException extends InputException {
  public InvalidRoundNumberInputException() {
    super("시도할 회수는 숫자만 입력 가능합니다.");
  }
}