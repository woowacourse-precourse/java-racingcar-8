package racingcar;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.util.InputValidator;

class InputValidatorTest {

  @Test
  @DisplayName("이름에 중복값이 있을 때 테스트")
  void validateDuplicates() {
    List<String> nameCollections = List.of("str", "str");

    InputValidator inputValidator = new InputValidator();
    Assertions.assertThrows(IllegalArgumentException.class,
        () -> inputValidator.validateCarNames(nameCollections));
  }

  @Test
  @DisplayName("이름이 빈값 일때 테스트")
  void validateSpaceLength() {
    //trim 을 거치기 때문에 공백만 있으면 "" 이렇게 됨
    List<String> nameCollections = List.of("", "str");

    InputValidator inputValidator = new InputValidator();
    Assertions.assertThrows(IllegalArgumentException.class,
        () -> inputValidator.validateCarNames(nameCollections));
  }

  @Test
  @DisplayName("이름이 5글자가 넘을때 테스트")
  void validateMaxLength() {
    List<String> nameCollections = List.of("abcdefg", "str");

    InputValidator inputValidator = new InputValidator();
    Assertions.assertThrows(IllegalArgumentException.class,
        () -> inputValidator.validateCarNames(nameCollections));
  }

  @Test
  @DisplayName("사용자가 입력하는 횟수가 숫자가 맞는지 테스트")
  void convertToInt() {
    String input = "0";
    InputValidator inputValidator = new InputValidator();
    Assertions.assertThrows(IllegalArgumentException.class,
        () -> inputValidator.convertToInt(input));
  }
}