package racingcar.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.util.ExceptionMessages;

public class RacingCarsTest {
    @DisplayName("[예외] 하나의 자동차만 들어온 경우")
    @Test
    void handleOnlyOneCar(){
        String[] testCarNameArray = {"pobi"};
        List<String> testCarNameList = Arrays.asList();
        assertThatThrownBy(() -> new RacingCars(testCarNameList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining(ExceptionMessages.ONLY_ONE_CAR.get());
    }
}
