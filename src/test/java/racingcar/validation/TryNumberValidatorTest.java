package racingcar.validation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class TryNumberValidatorTest {
  private TryNumberValidator tryNumberValidator;

  @BeforeEach
  void setUp() {
    tryNumberValidator = new TryNumberValidator();
  }

  @Test
  void 정상_테스트() {
    int result = tryNumberValidator.validateAll("5");
    assertThat(result).isEqualTo(5);
  }

  @Test
  void 숫자_아닐_경우_테스트() {
    assertThatThrownBy(() -> tryNumberValidator.validateAll("num"))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("시도 횟수는 숫자이어야 합니다.");
  }

  @Test
  void 시도_횟수_하나_이상_테스트() {
    assertThatThrownBy(() -> tryNumberValidator.validateAll("0"))
        .isInstanceOf(IllegalArgumentException.class)
        .hasMessageContaining("시도할 횟수는 1 이상이어야 합니다.");
  }
}
