package racingcar.model;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.util.InputHandler;

public class InputHandlerTest {
    private InputHandler inputHandler;

    @BeforeEach
    void setUp(){
        inputHandler = new InputHandler();
    }

    @Test
    void 입력된_이름을_정상적으로_파싱한다(){
        String carNames = "pobi,woni,jun";

        String [] parsedCarNames = {"pobi", "woni", "jun"};
        Assertions.assertArrayEquals(parsedCarNames, inputHandler.parseCarNames(carNames));
    }

    @Test
    void 시도_횟수가_1보다_작을_경우_예외를_던진다(){
        int attemptsCount = 0;

        Assertions.assertThrows(IllegalArgumentException.class, ()-> {
            inputHandler.validateAttemptsCount(attemptsCount);
        });
    }

}
