package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.*;

class WinnersTest {

    @Test
    @DisplayName("최대 position을 가진 자동차 이름(복수 가능)을 반환한다")
    void find_winners_by_max_position() {
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");
        Car jun  = new Car("jun");

        // 위치 수동 조정
        pobi.moveIf(true); // 1
        woni.moveIf(true); // 1
        woni.moveIf(true); // 2
        // jun은 0

        List<String> winners = Winners.find(Arrays.asList(pobi, woni, jun)); // ← 아직 없음 → 빨간 실패 정상
        assertThat(winners).containsExactly("woni");
    }

    @Test
    @DisplayName("공동 우승 처리 (원래 리스트 순서 보장)")
    void multiple_winners_keep_original_order() {
        Car a = new Car("a");
        Car b = new Car("b");
        a.moveIf(true); // 1
        b.moveIf(true); // 1

        List<String> winners = Winners.find(Arrays.asList(a, b));
        assertThat(winners).containsExactly("a", "b");
    }
}
