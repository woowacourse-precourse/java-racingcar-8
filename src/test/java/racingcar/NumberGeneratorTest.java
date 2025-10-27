package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class NumberGeneratorTest {

    @Test
    @DisplayName("랜덤 생성기는 0 이상 9 이하의 정수를 반환한다")
    void next_returns_0_to_9() {
        NumberGenerator gen = new RandomNumberGenerator(); // 아직 없음 → 빨간 실패가 정상
        for (int i = 0; i < 100; i++) {
            int n = gen.next();
            assertThat(n).isBetween(0, 9);
        }
    }
}
