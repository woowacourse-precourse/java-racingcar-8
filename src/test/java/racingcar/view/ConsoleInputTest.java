package racingcar.view;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.CarGroup;

class ConsoleInputTest {

    private InputStream in;
    private PrintStream out;
    private ByteArrayOutputStream mockOut;

    @BeforeEach
    void setUp() {
        in = System.in;
        out = System.out;

        mockOut = new ByteArrayOutputStream();
        System.setOut(new PrintStream(mockOut));

        Console.close();
    }

    @AfterEach
    void tearDown() {
        Console.close();
        System.setIn(in);
        System.setOut(out);
    }

    @Test
    @DisplayName("올바른 자동차 이름들을 입력하면 Cars 객체를 생성한다.")
    void inputCarName() {
        // given
        String input = "pobi,woni,jun";
        provideInput(input);
        ConsoleInput consoleInput = new ConsoleInput();

        // when
        CarGroup carGroup = consoleInput.inputCarName();

        // then
        assertThat(carGroup).isNotNull();
        assertThat(carGroup.asList()).extracting(Car::getName)
                .containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("자동차 이름이 공백일 경우 예외가 발생한다.")
    void validateNullName() throws Exception {
        //given
        String input = "pobi, ,jun";
        provideInput(input);
        ConsoleInput consoleInput = new ConsoleInput();

        // expect
        assertThatThrownBy(consoleInput::inputCarName)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 공백일 수 없습니다.");
    }

    @Test
    @DisplayName("중복된 자동차 이름이 있을 경우 예외가 발생한다.")
    void validateDuplicateName() throws Exception {
        //given
        String input = "pobi,pobi";
        provideInput(input);
        ConsoleInput consoleInput = new ConsoleInput();

        // expect
        assertThatThrownBy(consoleInput::inputCarName)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 중복될 수 없습니다.");
    }

    @Test
    @DisplayName("올바른 시도 횟수를 입력하면 정수를 반환한다.")
    void inputCount() {
        // given
        String input = "5";
        provideInput(input);
        ConsoleInput consoleInput = new ConsoleInput();

        // when
        int count = consoleInput.inputCount();

        // then
        assertThat(count).isEqualTo(5);
    }

    @Test
    @DisplayName("숫자가 아닌 이동 횟수를 입력하면 예외가 발생한다.")
    void validateNoNumberCount() throws Exception {
        //given
        String input = "abc";
        provideInput(input);
        ConsoleInput consoleInput = new ConsoleInput();

        // expect
        assertThatThrownBy(consoleInput::inputCount)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이동 횟수는 숫자여야 합니다.");
    }

    @Test
    @DisplayName("정수가 아닌 이동 횟수를 입력하면 예외가 발생한다.")
    void validateNegativeCount() throws Exception {
        //given
        String input = "-1";
        provideInput(input);
        ConsoleInput consoleInput = new ConsoleInput();

        // expect
        assertThatThrownBy(consoleInput::inputCount)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("이동 횟수는 음수일 수 없습니다.");
    }

    private void provideInput(String input) {
        System.setIn(new ByteArrayInputStream(input.getBytes()));
    }
}