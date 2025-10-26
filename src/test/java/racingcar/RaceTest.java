package racingcar;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class RaceTest {

    @DisplayName("문자열 배열을 받아서 자동차 리스트로 저장한다.")
    @Test
    void 레이스게임_생성_테스트() {
        Race constructorTest = new Race(new String[]{"pobi"});

        assertThat(constructorTest.lineUp()).contains("pobi");
    }
}
