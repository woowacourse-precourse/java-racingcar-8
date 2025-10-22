package racingcar.parser;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CarNameInputParserTest {

    private final CarNameInputParser carNameInputParser = new CarNameInputParser();

    private List<String> names = new ArrayList<>();

    @BeforeEach
    void before() {
        this.names.clear();
    }

    @DisplayName("외부에서 입력 받은 자동차 이름 형식을 분리 하면 list에 저장 된다.")
    @Test
    void input_car_name_list_in_success() {
        // given
        String input = "car1,car2,car3,car4";

        // when
        names = carNameInputParser.defaultParser(input);

        // then
        Assertions.assertThat(names)
                .hasSize(4)
                .contains("car1", "car2", "car3", "car4");
    }

    @DisplayName("구분자로 분리 된 자동차 이름 양쪽에 공백이 있으면 제거 한다.")
    @Test
    void car_name_trem_success() {
        // given
        String input = "   car1   ,   car2   ,   car3   , car 4";

        // when
        names = carNameInputParser.defaultParser(input);

        // then
        Assertions.assertThat(names)
                .hasSize(4)
                .contains("car1", "car2", "car3", "car 4");
    }
}