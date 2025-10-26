package racingcar.controller;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import camp.nextstep.edu.missionutils.Console;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RacingcarControllerTest {

    private ByteArrayOutputStream outputStream;
    RacingcarController racingcarController = new RacingcarController();

    private void setInput(String s) {
        System.setIn(new ByteArrayInputStream(s.getBytes()));
    }

    @BeforeEach
    void beforeEach() {
        outputStream = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void afterEach() {
        Console.close();
    }

    @Test
    void 정상적인_이름이_콤파를_통해_구분되어_들어온다() {
        setInput("pororo,crong,eddy\n");

        String[] names = racingcarController.getNameList();

        assertArrayEquals(new String[]{"pororo", "crong", "eddy"}, names);

    }

    @Test
    void 이름이_하나만_들어와도_정상적으로_처리된다() {
        setInput("pororo\n");

        String[] names = racingcarController.getNameList();

        assertArrayEquals(new String[]{"pororo"}, names);
    }

    @Test
    void 이름으로_빈문자열이_들어오면_IllegalArgumentException을_발생시킨다() {
        setInput("pobi,,jun\n");

        assertThrows(IllegalArgumentException.class, racingcarController::getNameList);
    }

    @Test
    void 시도횟수에_정수가_들어오면_정상적으로_처리된다() {
        setInput("5\n");

        int count = racingcarController.getTryCount();

        assertThat(count).isEqualTo(5);
    }

    @Test
    void 시도횟수에_정수가_아닌_문자가_들어오면_IllegalArgumentException을_발생시킨다() {
        setInput("abc\n");

        assertThrows(IllegalArgumentException.class, racingcarController::getTryCount);
    }

    @Test
    void 정상적으로_승자의_이름을_출력한다() {
        String[] names = {"pororo", "crong"};
        int[] states = {3, 0};

        racingcarController.printCurrentStates(names, states);

        String out = outputStream.toString();
        assertTrue(out.contains("pororo : ---"));
        assertTrue(out.contains("crong : "));
    }
}
