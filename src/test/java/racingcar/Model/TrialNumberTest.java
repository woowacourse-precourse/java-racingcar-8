package racingcar.Model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatNoException;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class TrialNumberTest {

    @Test
    void 횟수입력_영어_예외발생(){
        assertThatThrownBy(() -> new TrialNumber("number"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 횟수입력_0_예외발생(){
        assertThatThrownBy(() -> new TrialNumber("0"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 정상적인_횟수입력(){
        assertThatNoException().isThrownBy(() -> new TrialNumber("5"));
    }

}