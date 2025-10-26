package racingcar.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RacingcarServiceTest {

    private ByteArrayOutputStream outputStream;
    RacingcarService racingcarService = new RacingcarService();

    private void setInput(String s) {
        System.setIn(new ByteArrayInputStream(s.getBytes()));
    }

    @BeforeEach
    void setUp() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @Test
    void 입력이_정상적이라면_정상적인_출력이_포함된다() {
        setInput("pororo,crong\n2\n");

        racingcarService.startRace();

        String out = outputStream.toString();
        assertTrue(out.contains("경주할 자동차 이름을 입력하세요."));
        assertTrue(out.contains("시도할 횟수는 몇 회인가요?"));
        assertTrue(out.contains("pororo"));
        assertTrue(out.contains("crong"));
        assertTrue(out.contains("최종 우승자 :"));
    }

    @Test
    void 정상적이지_않은_입력이_들어오면_IllegalArgumentException을_발생시킨다() {
        setInput("pobi,,woni\n3\n");

        assertThrows(IllegalArgumentException.class, racingcarService::startRace);
    }
}
