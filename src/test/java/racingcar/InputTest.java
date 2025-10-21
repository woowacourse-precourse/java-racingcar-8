package racingcar;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;
import racingcar.model.Racing;

public class InputTest {

    @Test
    void 입력_변환_테스트() {
        String names = "pobi,woni,jun";
        String round = "5";

        Racing racing = Racing.fromInput(names, round);

        Assertions.assertEquals(racing.getCars(), List.of(new Car("pobi", 0), new Car("woni", 0), new Car("jun", 0)));
        Assertions.assertEquals(racing.getRoundCount(), 5);
    }
}
