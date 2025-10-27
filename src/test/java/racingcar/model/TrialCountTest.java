package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class TrialCountTest {

    @Test
    @DisplayName("시도 횟수 생성")
    void createTrialCount() {
        TrialCount trialCount = new TrialCount("5");

        assertThat(trialCount.getValue()).isEqualTo(5);
    }

    @Test
    @DisplayName("예외 - 빈 문자열로 시도 횟수 생성")
    void createTrialCountWithEmptyName() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new TrialCount(""))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외 - null로 시도 횟수 생성")
    void createTrialCountWithNullName() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new TrialCount(null))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외 - 문자열로 시도 횟수 생성")
    void createTrialCountWithNonNumericString() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new TrialCount("youngseo"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외 - 0으로 시도 횟수 생성")
    void createTrialCountWithZero() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new TrialCount("0"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    @DisplayName("예외 - 음수로 시도 횟수 생성")
    void createTrialCountWithNegativeNumber() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> new TrialCount("-1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
}
