package racingcar.model;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.dto.CarStatementDTO;

import java.util.ArrayList;
import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.*;

public class TryCountTest {
    @Test
    @DisplayName("시행 횟수 입력 받기")
    public void tryCount() {
        TryCount a = new TryCount("2");
        int b = a.getCount();
        assertThat(b).isEqualTo(2);
    }

    @Test
    @DisplayName("시행 횟수 0회 이하인 경우 예외 처리")
    public void invalidTryCount() {
        assertThatThrownBy(() -> new TryCount("-1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("1 미만 불가");
    }

    @Test
    @DisplayName("시행 횟수 유효하지 않은 문자 예외 처리")
    public void inputIsNotDigit() {
        assertThatThrownBy(() -> new TryCount("a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("숫자만 가능");
    }
}
