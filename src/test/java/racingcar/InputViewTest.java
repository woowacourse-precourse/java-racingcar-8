package racingcar;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputViewTest {

  @Test
  @DisplayName("문자열 파싱 확인")
  void readCarNames(){
    String input = "pobi,woni,jun";
    InputView inputView = new InputView();

    List<String> strings = inputView.readCarNames(input);
    Assertions.assertThat(strings).containsExactly("pobi", "woni", "jun");
  }
}