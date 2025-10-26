package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

public class RacingGameTest {

    @Test
    @DisplayName("단독 우승자 판별")
    void findSingleWinner() {
        // given
        // 테스트에서는 Validator.validateCarNames를 직접 호출할 필요 없이,
        // RacingGame 생성자가 Validator를 잘 사용하는지 간접적으로 확인합니다.
        RacingGame game = new RacingGame("pobi,woni,jun");
        List<Car> cars = game.getCars();

        // 가짜로 이동시킵니다 (Randoms 대신).
        // pobi만 3번 전진
        cars.get(0).move(4); // 전진
        cars.get(0).move(4); // 전진
        cars.get(0).move(4); // 전진

        // woni는 1번 전진
        cars.get(1).move(4); // 전진

        // jun은 2번 전진
        cars.get(2).move(4); // 전진
        cars.get(2).move(4); // 전진

        // when
        List<String> winners = game.findWinners();

        // then
        assertThat(winners).containsExactly("pobi");
    }

    @Test
    @DisplayName("공동 우승자 판별")
    void findJointWinners() {
        // given
        RacingGame game = new RacingGame("pobi,woni,jun");
        List<Car> cars = game.getCars();

        // pobi, jun 2번 전진
        cars.get(0).move(4); // 전진
        cars.get(0).move(4); // 전진
        cars.get(2).move(4); // 전진
        cars.get(2).move(4); // 전진

        // woni 1번 전진
        cars.get(1).move(4); // 전진

        // when
        List<String> winners = game.findWinners();

        // then
        // 우승자는 pobi와 jun 두 명이어야 합니다.
        assertThat(winners).containsExactly("pobi", "jun");
    }

    @Test
    @DisplayName("자동차 이름 유효성 검사 통합 테스트")
    void carNameValidationIntegration() {
        // RacingGame 생성 시 Validator가 이름 검증을 실패시켜야 함

        // 5자가 넘는 이름이 포함된 경우 예외 발생
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new RacingGame("pobi,woni,longname"))
                .withMessageContaining("5자 이하");

        // 빈 이름이 포함된 경우 예외 발생
        assertThatIllegalArgumentException()
                .isThrownBy(() -> new RacingGame("pobi,,jun"))
                .withMessageContaining("비어있을 수 없습니다");
    }
}
