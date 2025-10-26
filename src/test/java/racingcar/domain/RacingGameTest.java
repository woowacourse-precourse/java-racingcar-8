package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.*;

public class RacingGameTest {

    static class AlwaysMoveStrategy extends RandomMoveStrategy {
        @Override
        public boolean canMove() {
            return true;
        }
    }

    static class NeverMoveStrategy extends RandomMoveStrategy {
        @Override
        public boolean canMove() {
            return false;
        }
    }

    @Test
    @DisplayName("attempts 횟수만큼 RoundSnapshot이 생성된다")
    void 시도횟수만큼_스냅샷_생성() {
        assertSimpleTest(() -> {
            Cars cars = new Cars(List.of(new Car("pobi"), new Car("woni")));
            RacingGame game = new RacingGame(cars, 3, new NeverMoveStrategy());

            List<RoundSnapshot> snapshots = game.play();

            assertThat(snapshots).hasSize(3);
        });
    }

    @Test
    @DisplayName("항상 이동 전략이면 각 라운드마다 위치가 1씩 증가한다")
    void 항상이동전략_위치증가_확인() {
        assertSimpleTest(() -> {
            Car pobi = new Car("pobi");
            Car woni = new Car("woni");
            Cars cars = new Cars(List.of(pobi, woni));
            RacingGame game = new RacingGame(cars, 3, new AlwaysMoveStrategy());

            List<RoundSnapshot> snapshots = game.play();

            // 마지막 snapshot 기준으로 모든 차의 위치가 3이어야 함
            RoundSnapshot lastRound = snapshots.getLast();
            assertThat(lastRound.getCars())
                    .allMatch(car -> car.position() == 3);
        });
    }

    @Test
    @DisplayName("이동하지 않는 전략이면 모든 자동차의 위치는 항상 0이다")
    void 이동불가전략_위치유지() {
        assertSimpleTest(() -> {
            Car pobi = new Car("pobi");
            Car woni = new Car("woni");
            Cars cars = new Cars(List.of(pobi, woni));
            RacingGame game = new RacingGame(cars, 5, new NeverMoveStrategy());

            List<RoundSnapshot> snapshots = game.play();

            assertThat(snapshots)
                    .allSatisfy(snapshot ->
                            assertThat(snapshot.getCars())
                                    .allMatch(car -> car.position() == 0)
                    );
        });
    }

    @Test
    @DisplayName("라운드별로 위치가 누적 증가하는지 확인")
    void 라운드별_누적증가_확인() {
        assertSimpleTest(() -> {
            Car pobi = new Car("pobi");
            Cars cars = new Cars(List.of(pobi));
            RacingGame game = new RacingGame(cars, 3, new AlwaysMoveStrategy());

            List<RoundSnapshot> snapshots = game.play();

            assertThat(snapshots.get(0).getCars().get(0).position()).isEqualTo(1);
            assertThat(snapshots.get(1).getCars().get(0).position()).isEqualTo(2);
            assertThat(snapshots.get(2).getCars().get(0).position()).isEqualTo(3);
        });
    }
}
