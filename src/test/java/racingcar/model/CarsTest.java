package racingcar.model;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarsTest {
    @Test
    @DisplayName("문자열 리스트를 받아 객체 리스트로")
    void constructorTest() {
        String a = "pobi,woni,jun";
        List<String> b = List.of(a.split(","));

        Cars cars = new Cars(b);
        assertThat(cars.getCars().size()).isEqualTo(3);
    }

}
