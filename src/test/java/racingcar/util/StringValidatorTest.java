package racingcar.util;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.Test;
import racingcar.domain.RacingCar;

import java.util.ArrayList;
import java.util.List;

public class StringValidatorTest {

    @Test
    void 자동차_이름_중복_검사() {
        List<RacingCar> carList = new ArrayList<>();
        carList.add(new RacingCar("car1", 0));
        carList.add(new RacingCar("car2", 0));

        assertThat(StringValidator.validateName("car3", carList)).isTrue();

        assertThat(StringValidator.validateName("car1", carList)).isFalse();
        assertThat(StringValidator.validateName("car2", carList)).isFalse();
    }

}
