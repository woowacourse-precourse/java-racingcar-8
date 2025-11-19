package racingcar;

import static org.assertj.core.api.Assertions.assertThatCode;

import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("InputValidator 테스트")
class InputValidatorTest {

  private final InputValidator validator = new InputValidator();

  @ParameterizedTest
  @ValueSource(strings = { "pobi", "a,   b,c", "한글,abvc", "a1,b2,c3,d4,e5,over6", "overChar,pobi" })
  @DisplayName("잘못된 데이터 형식을 입력할 경우 예외가 발생한다.")
  void validateCarNames(String input) {
    // given
    // when
    // then
    assertThatCode(() -> validator.carNames(input)).isInstanceOf(CarNamesException.class);
  }

  @ParameterizedTest
  @ValueSource(strings = { "pobi,woni,pobi", "pobi,pobi" })
  @DisplayName("중복된 자동차 이름이 있을 경우 예외가 발생한다.")
  void validateUniqueCarNames(String input) {
    // given
    // when
    // then
    assertThatCode(() -> validator.carNames(input)).isInstanceOf(CarNamesException.class);
  }

  @ParameterizedTest
  @MethodSource("TryCountData")
  @DisplayName("잘못된 데이터 형식을 입력할 경우 예외가 발생한다.")
  void validateTryCount(String input) {
    // given
    // when
    // then
    assertThatCode(() -> validator.tryCount(input)).isInstanceOf(TryCountException.class);
  }

  private static Stream<Object> TryCountData() {
    return Stream.of(
        "0",
        "10",
        "11",
        "a",
        "");
  }
}
