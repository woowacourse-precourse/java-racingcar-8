package racingcar.domain;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;

public class RacingTest {

    @Test
    void 자동차_이름으로_객체_리스트_생성() {
        Racing racing = new Racing(List.of("pobi", "woni"));
        assertThat(racing.getCars()).hasSize(2);
    }

    @Test
    void 우승자_계산_테스트() {
        Racing racing = new Racing(List.of("pobi", "woni", "jun"));
        racing.getCars().getFirst().move();
        List<String> winners = racing.findWinner();
        assertThat(winners).contains("pobi");
    }

    @Test
    void moveAll_반복_호출_후_상태_비교() {
        assertRandomNumberInRangeTest(() -> {
            Racing racing = new Racing(List.of("pobi", "woni"));

            // 1라운드: pobi=4(전진), woni=3(정지)
            racing.moveAll();
            assertThat(racing.getCars().get(0).getStatus()).isEqualTo("pobi : -");
            assertThat(racing.getCars().get(1).getStatus()).isEqualTo("woni : ");

            // 2라운드: pobi=9(전진), woni=4(전진)
            racing.moveAll();
            assertThat(racing.getCars().get(0).getStatus()).isEqualTo("pobi : --");
            assertThat(racing.getCars().get(1).getStatus()).isEqualTo("woni : -");

            // 3라운드: pobi=0(정지), woni=7(전진)
            racing.moveAll();
            assertThat(racing.getCars().get(0).getStatus()).isEqualTo("pobi : --");
            assertThat(racing.getCars().get(1).getStatus()).isEqualTo("woni : --");
        }, 4, 3, 9, 4, 0, 7);
    }

    @Test
    void findWinner_동점자_존재_케이스() {
        assertRandomNumberInRangeTest(() -> {
            Racing racing = new Racing(List.of("pobi", "woni", "jun"));

            // 3라운드 진행 (각 라운드 당 3회 랜덤 소비)
            racing.moveAll(); // pobi=4, woni=4, jun=0
            racing.moveAll(); // pobi=3, woni=2, jun=5
            racing.moveAll(); // pobi=9, woni=1, jun=4

            List<String> winners = racing.findWinner();
            assertThat(winners).containsExactlyInAnyOrder("pobi", "jun");
        }, 4, 4, 0, 3, 2, 5, 9, 1, 4);
    }
}
