package racingcar.model;


import static org.assertj.core.api.Assertions.assertThat;

import java.util.ArrayDeque;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.common.policy.MovePolicy;

class ParticipantsTest {

    static final class AlwaysMoves implements MovePolicy {
        @Override
        public boolean movable() {
            return true;
        }
    }

    static final class NeverMoves implements MovePolicy {
        @Override
        public boolean movable() {
            return false;
        }
    }

    final class SequenceMovePolicy implements MovePolicy {
        private final ArrayDeque<Boolean> seq;

        SequenceMovePolicy(List<Boolean> booleans) {
            this.seq = new ArrayDeque<>(booleans);
        }

        @Override
        public boolean movable() {
            return !seq.isEmpty() && seq.poll();
        }
    }

    @Test
    @DisplayName("moveAll은 모든 차량에 같은 정책을 적용한다")
    void moveAll_applies_policy() {
        Participants ps = new Participants(List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        ));

        ps.moveAll(new AlwaysMoves());
        var statuses = ps.getRaceStatus();

        assertThat(statuses).extracting("name").containsExactly("pobi", "woni");
        assertThat(statuses).extracting("position").containsExactly(1, 1);

        ps.moveAll(new NeverMoves());
        var after = ps.getRaceStatus();
        assertThat(after).extracting("position").containsExactly(1, 1);
    }

    @Test
    @DisplayName("우승자 계산은 최대 이동 거리 동률을 모두 포함한다")
    void winners_include_ties() {
        Car a = new Car(new CarName("a"));
        Car b = new Car(new CarName("b"));
        Participants ps = new Participants(List.of(a, b));

        ps.moveAll(new SequenceMovePolicy(List.of(true, false)));

        assertThat(ps.getWinner()).containsExactly("a");

        ps.moveAll(new SequenceMovePolicy(List.of(false, true)));
        assertThat(ps.getWinner()).containsExactlyInAnyOrder("a", "b");
    }
}