package racingcar.Model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatNoException;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class CarsTest {

    @Test
    void 자동차_이름이_공백이면_예외발생(){
        List<String> nameList = List.of("");

        assertThatThrownBy(() -> new Cars(nameList))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차_이름이_5자초과이면_예외발생(){
        List<String> nameList = List.of("fiveletters", "caca");

        assertThatThrownBy(() -> new Cars(nameList))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 중복된_자동차_이름_예외발생(){
        List<String> nameList = List.of("caca", "caca");

        assertThatThrownBy(() -> new Cars(nameList))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 자동차이름_정상(){
        List<String> nameList = List.of("this", "car");

        assertThatNoException().isThrownBy(() -> new Cars(nameList));
    }

    @Test
    void 자동차1대이면_예외발생(){
        List<String> nameList = List.of("one");

        assertThatThrownBy(() -> new Cars(nameList))
                .isInstanceOf(IllegalArgumentException.class);
    }
}