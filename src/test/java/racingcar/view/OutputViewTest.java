package racingcar.view;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest {

    @DisplayName("라운드 결과 문자열은 '이름 : ---' 형식으로 생성되어야 한다")
    @Test
    void 라운드_결과_문자열_포맷_테스트() {
        // given
        Car pobi = new Car("pobi");
        Car woni = new Car("woni");

        pobi.moveIfPossible(4); // pobi -> 1
        pobi.moveIfPossible(9); // pobi -> 2
        woni.moveIfPossible(7); // woni -> 1

        Cars cars = new Cars(List.of(pobi, woni));

        // when
        List<String> lines = OutputView.formatRoundResult(cars);

        // then
        assertThat(lines).containsExactly("pobi : --", "woni : -");
    }

    @DisplayName("최종 우승자 문자열은 '최종 우승자 : pobi' 형식으로 생성되어야 한다")
    @Test
    void 단독_우승_문자열_포맷_테스트() {
        // given
        List<String> winners = List.of("pobi");

        // when
        String line = OutputView.formatWinners(winners);

        // then
        assertThat(line).isEqualTo("최종 우승자 : pobi");
    }

    @DisplayName("최종 우승자 문자열은 '최종 우승자 : pobi, jun' 형식으로 생성되어야 한다")
    @Test
    void 공동_우승_문자열_포맷_테스트() {
        // given
        List<String> winners = List.of("pobi", "jun");

        // when
        String line = OutputView.formatWinners(winners);

        // then
        assertThat(line).isEqualTo("최종 우승자 : pobi, jun");
    }
}