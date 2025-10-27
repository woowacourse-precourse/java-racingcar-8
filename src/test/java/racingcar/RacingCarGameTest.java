package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.Map;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RacingCarGameTest {

    private PrintStream standardOut;
    private OutputStream captor;

    RacingCarGame racingCarGame = new RacingCarGame();

    @BeforeEach
    void beforeEach() {
        this.standardOut = System.out;
        this.captor = new ByteArrayOutputStream();
        System.setOut(new PrintStream(this.captor));
    }

    @AfterEach
    void afterEach() {
        Console.close(); // Console 내부 Scanner 닫기
        System.setOut(this.standardOut);
    }


    @Test
    void 자동차이름_읽기_테스트() {
        setInput("pobi,woni");
        racingCarGame.readCarNames();
        Assertions.assertThat(output()).contains("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        Map<String, Integer> carMap = racingCarGame.getCarMap();
        Assertions.assertThat(carMap).hasSize(2);
        Assertions.assertThat(carMap).containsEntry("pobi", 0);
        Assertions.assertThat(carMap).containsEntry("woni", 0);
        System.setOut(this.standardOut);
    }

    @Test
    void 자동차이름_읽기_예외테스트() {
        setInput("pobi,sonnii");
        Assertions.assertThatThrownBy(() -> racingCarGame.readCarNames())
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("자동차 이름은 5자 이하만 가능합니다.");
    }

    @Test
    void 게임횟수_읽기_테스트() {
        setInput("5");
        Assertions.assertThat(racingCarGame.receiceNumOfGames()).isEqualTo(5);
    }

    @Test
    void 게임횟수_읽기_예외_테스트() {
        setInput("ㅅ");
        Assertions.assertThatThrownBy(() -> racingCarGame.receiceNumOfGames())
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessageContaining("정수가 아닌 값을 입력했습니다.");
    }

    private static void setInput(String... args) {
        byte[] buf = String.join("\n", args).getBytes();
        System.setIn(new ByteArrayInputStream(buf));
    }

    private final String output() {
        return this.captor.toString().trim();
    }
}
