package racingcar;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.view.InputSplitter;

class InputSplitterTest {

  @Test
  @DisplayName("문자열 파싱 확인")
  void readCarNames() {
    String input = "pobi,woni,jun";
    InputSplitter inputSplitter = new InputSplitter();

    List<String> strings = inputSplitter.readCarNames(input);
    Assertions.assertThat(strings).containsExactly("pobi", "woni", "jun");
  }
}