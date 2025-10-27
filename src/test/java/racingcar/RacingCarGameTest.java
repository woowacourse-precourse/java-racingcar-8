package racingcar;


import static org.junit.jupiter.api.Assertions.assertThrows;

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

    @Test
    void 읽기_테스트() {
        setInput("pobi,woni");
        racingCarGame.readCarNames();
        Assertions.assertThat(output()).contains("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        Map<String, Integer> carMap = racingCarGame.getCarMap();
        Assertions.assertThat(carMap).hasSize(2);
        Assertions.assertThat(carMap).containsEntry("pobi", 0);
        Assertions.assertThat(carMap).containsEntry("woni", 0);
        System.setOut(this.standardOut);
    }


    private static void setInput(String ... args) {
        byte[] buf = String.join("\n", args).getBytes();
        System.setIn(new ByteArrayInputStream(buf));
    }

    private final String output() {
        return this.captor.toString().trim();
    }
}
