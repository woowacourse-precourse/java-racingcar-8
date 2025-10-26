package racingcar;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StarterTest {

    private Starter starter;

    @BeforeEach
    void setUp() {
        starter = new Starter();
    }

    @Test
    void 자동차_설정_테스트() {

        List<String> inputNames = Arrays.asList("pobi", "java");

        List<Car> cars = starter.setCars(inputNames);

        assertThat(cars).hasSize(2);
        assertThat(cars.get(0).getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName()).isEqualTo("java");
    }

    @Test
    void 자동차_이름_정상_입력_테스트() {
        String inputCarName = "pobi, java";
        starter.validateNameLength(inputCarName);
    }

    @Test
    void 자동차_이름_예외_입력_테스트() {
        String inputCarName = "pobi, javaji";
        assertThatThrownBy(() -> starter.validateNameLength(inputCarName))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Messages.ILLEGAL_NAME_LENGTH.getMessage());
    }

    @Test
    void 자동차_이름_정상_변환_테스트() {
        String inputCarName = "pobi, java";

        List<String> names = starter.changeStringToList(inputCarName);

        assertThat(names).containsExactly("pobi", "java");
    }

    @Test
    void 시도_횟수_정상_입력_테스트() {
        String inputTrial = "3";
        starter.validateInteger(inputTrial);
    }

    @Test
    void 시도_횟수_예외_입력_테스트() {
        String inputTrial = "pobi, javaji";
        assertThatThrownBy(() -> starter.validateInteger(inputTrial))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(Messages.TRY_COUNT_NUMBER_ONLY.getMessage());
    }
}
