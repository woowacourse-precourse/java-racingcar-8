package racingcar.io.output;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OutputPresenterTest {

    @Test
    @DisplayName("게임 결과를 정상적으로 출력한다.")
    void should_present_game_result() {
        String expectedOutput =
                "car1 : ---\n" +
                        "car2 : --\n" +
                        "car3 : ----\n";

        Map<String, Integer> carPositions = new LinkedHashMap<>();
        carPositions.put("car1", 3);
        carPositions.put("car2", 2);
        carPositions.put("car3", 4);

        String actualOutput = OutputPresenter.round(carPositions);
        assertEquals(expectedOutput, actualOutput);
    }

    @Test
    @DisplayName("우승자를 정상적으로 출력한다.")
    void should_present_winners() {
        String expectedOutput = "최종 우승자 : car1, car3";

        String actualOutput = OutputPresenter.winners(List.of(new String[]{"car1", "car3"}));
        assertEquals(expectedOutput, actualOutput);
    }
}
