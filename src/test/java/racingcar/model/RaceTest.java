package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.groups.Tuple.tuple;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.common.policy.MovePolicy;
import racingcar.snapshot.CarStatus;

class RaceTest {

    static final class AlwaysMoves implements MovePolicy {
        @Override
        public boolean movable() {
            return true;
        }
    }

    private Participants participants(String... names) {
        return new Participants(
                List.of(names).stream().map(CarName::new).map(Car::new).toList()
        );
    }

    @Test
    @DisplayName("라운드 수가 0 이하이면 예외 발생")
    void rounds_must_be_positive() {
        Participants ps = participants("a", "b");
        assertThatThrownBy(() -> Race.of(ps, 0))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Race.of(ps, -1))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("한 라운드 진행 시 참가자 이동 후 남은 라운드가 1 감소한다")
    void proceedOneRound_decrements_and_moves() {
        Race race = Race.of(participants("pobi", "woni"), 2);

        race.proceedOneRound(new AlwaysMoves());

        assertThat(race.hasNextRound()).isTrue();
        assertThat(race.getRaceStatus().statuses())
                .extracting(CarStatus::position)
                .containsExactly(1, 1);
    }

    @Test
    @DisplayName("남은 라운드가 0이면 hasNextRound는 false를 반환한다")
    void hasNextRound_boundary() {
        Race race = Race.of(participants("a"), 1);

        race.proceedOneRound(new AlwaysMoves());

        assertThat(race.hasNextRound()).isFalse();
    }

    @Test
    @DisplayName("현재 레이스 상태 스냅샷을 반환한다")
    void getRaceStatus_returns_snapshot() {
        Race race = Race.of(participants("a", "b"), 1);

        var snap1 = race.getRaceStatus();
        assertThat(snap1.statuses()).hasSize(2);

        race.proceedOneRound(new AlwaysMoves());

        var snap2 = race.getRaceStatus();
        assertThat(snap2.statuses())
                .extracting(CarStatus::name, CarStatus::position)
                .containsExactlyInAnyOrder(
                        tuple("a", 1),
                        tuple("b", 1)
                );
    }
}
