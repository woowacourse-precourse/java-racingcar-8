package racingcar.io;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.dto.RacingCars;
import racingcar.service.dto.RoundHistory;

class IOConsoleHandlerTest {

    private final InputStream originalInputStream = System.in;

    IOHandler ioHandler = new IOConsoleHandler();

    @AfterEach
    void tearDown(){
        System.setIn(originalInputStream);
    }

    @Test
    void 시도횟수가_양수인_경우_정상적으로_응답함(){
        // given
        mockingInput("5");

        // when
        int result = ioHandler.getTryCount();

        // then
        assertEquals(5, result);
    }

    @Test
    void 시도횟수가_음수인_경우_정상적으로_IllegalArgumentException을_발생시킴(){
        // given
        mockingInput("-1");

        // when & then
        assertThatThrownBy(() -> ioHandler.getTryCount())
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도횟수가_0인_경우_정상적으로_IllegalArgumentException을_발생시킴(){
        // given
        mockingInput("0");

        // when & then
        assertThatThrownBy(() -> ioHandler.getTryCount())
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 시도횟수가_숫자가_아닌_경우_정상적으로_IllegalArgumentException을_발생시킴(){
        // given
        mockingInput("test");

        // when & then
        assertThatThrownBy(() -> ioHandler.getTryCount())
            .isInstanceOf(IllegalArgumentException.class);
    }

    private void mockingInput(String input) {
        InputStream inputByte = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputByte);
    }



}