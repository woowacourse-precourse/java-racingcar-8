package racingcar.input;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputTest {

    record TestReader(String carNames, String round) implements Reader {

        @Override
        public String readCarNames() {
            return carNames;
        }

        @Override
        public String readRound() {
            return round;
        }
    }

    @Test
    @DisplayName("정상 입력으로 Input 객체가 생성된다")
    void 정상_입력_테스트() {
        Reader reader = new TestReader("pobi,woni,jun", "5");

        Input input = Input.inputProcess(reader);

        assertThat(input.carNames()).containsExactly("pobi", "woni", "jun");
        assertThat(input.round()).isEqualTo(5);
    }

    @Test
    @DisplayName("자동차 이름 입력이 유효하지 않으면 예외가 발생한다")
    void 자동차_입력_예외_테스트() {
        assertThatThrownBy(() -> Input.inputProcess(new TestReader(null, "5")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름을 입력해야 합니다");

        assertThatThrownBy(() -> Input.inputProcess(new TestReader("", "5")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름을 입력해야 합니다");

        assertThatThrownBy(() -> Input.inputProcess(new TestReader("pobi!,woni", "5")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("한글, 영문, 숫자, 쉼표만 입력 가능합니다");

        assertThatThrownBy(() -> Input.inputProcess(new TestReader("pobi,verylongname", "5")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차 이름은 1 ~ 5글자여야 합니다");

        assertThatThrownBy(() -> Input.inputProcess(new TestReader("a,b,c,d,e,f,g,h,i,j,k", "5")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("자동차는 최대 10대까지 입력 가능합니다");
    }

    @Test
    @DisplayName("횟수 입력이 유효하지 않으면 예외가 발생한다")
    void 횟수_입력_예외_테스트() {
        assertThatThrownBy(() -> Input.inputProcess(new TestReader("pobi,woni", "abc")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("횟수는 숫자로 입력해야 합니다");

        assertThatThrownBy(() -> Input.inputProcess(new TestReader("pobi,woni", "0")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("횟수는 1 ~ 10 사이의 자연수로 입력해야 합니다");

        assertThatThrownBy(() -> Input.inputProcess(new TestReader("pobi,woni", "11")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("횟수는 1 ~ 10 사이의 자연수로 입력해야 합니다");
    }


}
