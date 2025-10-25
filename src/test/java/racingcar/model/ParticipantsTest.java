package racingcar.model;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ParticipantsTest {

    private static final MovePolicy Always = c -> true;
    private static final MovePolicy Never = c -> false;

    @Test
    @DisplayName("moveAll은 모든 차량에 같은 정책을 적용한다")
    void moveAll_applies_policy() {
        Participants ps = new Participants(List.of(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        ));

        ps.moveAll(Always);
        var statuses = ps.getRaceStatus();

        assertThat(statuses).extracting("name").containsExactly("pobi", "woni");
        assertThat(statuses).extracting("position").containsExactly(1, 1);

        ps.moveAll(Never);
        var after = ps.getRaceStatus();
        assertThat(after).extracting("position").containsExactly(1, 1);
    }

    @Test
    @DisplayName("우승자 계산은 최대 이동 거리 동률을 모두 포함한다")
    void winners_include_ties() {
        Car a = new Car(new CarName("a"));
        Car b = new Car(new CarName("b"));
        Participants ps = new Participants(List.of(a, b));

        // a만 2번 전진, b는 1번 전진
        ps.moveAll(c -> c == a);
        ps.moveAll(c -> c == a);
        ps.moveAll(c -> c == b);

        assertThat(ps.getWinner()).containsExactly("a");

        // b도 한 번 더 전진시켜 동률
        ps.moveAll(c -> c == b);
        assertThat(ps.getWinner()).containsExactlyInAnyOrder("a", "b");
    }
}