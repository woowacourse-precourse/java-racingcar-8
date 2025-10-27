package racingcar.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigInteger;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.model.dto.CarSnapshot;
import racingcar.model.dto.GameSnapshot;

class RacingGameTest {

    private static NumberGenerator fixedNumberGenerator(int value) {
        return (min, max) -> value;
    }

    private static NumberGenerator sequentialNumberGenerator(int... values) {
        int[] index = {0};
        return (min, max) -> values[index[0]++];
    }

    private static CarSnapshot getCar(GameSnapshot snapshot, int roundIdx, int carIdx) {
        return snapshot.roundSnapshots().get(roundIdx).carSnapshots().get(carIdx);
    }

    @Test
    void 정상적으로_RacingGame을_생성한다() {
        List<String> carNames = List.of("pobi", "woni", "jun");

        RacingGame game = new RacingGame(fixedNumberGenerator(0), carNames);

        assertThat(game).isNotNull();
    }

    @Test
    void playRounds를_호출하면_GameSnapshot을_반환한다() {
        List<String> carNames = List.of("pobi", "woni");
        RacingGame game = new RacingGame(fixedNumberGenerator(0), carNames);

        GameSnapshot snapshot = game.playRounds(new PlayCount(1));

        assertThat(snapshot.roundSnapshots()).hasSize(1);
        assertThat(snapshot.roundSnapshots().getFirst().carSnapshots()).hasSize(2);
        assertThat(getCar(snapshot, 0, 0).name()).isEqualTo("pobi");
        assertThat(getCar(snapshot, 0, 1).name()).isEqualTo("woni");
    }

    @Test
    void 숫자가_4_이상이면_자동차가_이동한다() {
        List<String> carNames = List.of("pobi");
        RacingGame game = new RacingGame(fixedNumberGenerator(4), carNames);

        GameSnapshot snapshot = game.playRounds(new PlayCount(1));

        assertThat(getCar(snapshot, 0, 0).position()).isEqualTo(BigInteger.ONE);
    }

    @Test
    void 숫자가_4_미만이면_자동차가_이동하지_않는다() {
        List<String> carNames = List.of("pobi");
        RacingGame game = new RacingGame(fixedNumberGenerator(3), carNames);

        GameSnapshot snapshot = game.playRounds(new PlayCount(1));

        assertThat(getCar(snapshot, 0, 0).position()).isEqualTo(BigInteger.ZERO);
    }

    @Test
    void 여러_라운드를_플레이할_수_있다() {
        List<String> carNames = List.of("pobi");
        RacingGame game = new RacingGame(fixedNumberGenerator(5), carNames);

        GameSnapshot snapshot = game.playRounds(new PlayCount(3));

        assertThat(snapshot.roundSnapshots()).hasSize(3);
        assertThat(getCar(snapshot, 2, 0).position()).isEqualTo(new BigInteger("3"));
    }

    @Test
    void 각_자동차는_독립적으로_이동한다() {
        List<String> carNames = List.of("pobi", "woni", "jun");
        RacingGame game = new RacingGame(sequentialNumberGenerator(5, 3, 4), carNames);

        GameSnapshot snapshot = game.playRounds(new PlayCount(1));

        assertThat(getCar(snapshot, 0, 0).position()).isEqualTo(BigInteger.ONE);
        assertThat(getCar(snapshot, 0, 1).position()).isEqualTo(BigInteger.ZERO);
        assertThat(getCar(snapshot, 0, 2).position()).isEqualTo(BigInteger.ONE);
    }

    @Test
    void 각_라운드의_상태가_모두_기록된다() {
        List<String> carNames = List.of("pobi");
        RacingGame game = new RacingGame(fixedNumberGenerator(5), carNames);

        GameSnapshot snapshot = game.playRounds(new PlayCount(3));

        assertThat(getCar(snapshot, 0, 0).position()).isEqualTo(BigInteger.ONE);
        assertThat(getCar(snapshot, 1, 0).position()).isEqualTo(new BigInteger("2"));
        assertThat(getCar(snapshot, 2, 0).position()).isEqualTo(new BigInteger("3"));
    }

    @Test
    void 일등이_1명인_경우() {
        List<String> carNames = List.of("pobi", "woni", "jun");
        RacingGame game = new RacingGame(sequentialNumberGenerator(5, 3, 0), carNames);

        game.playRounds(new PlayCount(1));
        List<String> firstPlaceCars = game.getFirstPlaceCars();

        assertThat(firstPlaceCars).containsExactly("pobi");
    }

    @Test
    void 일등이_여러_명인_경우() {
        List<String> carNames = List.of("pobi", "woni", "jun");
        RacingGame game = new RacingGame(sequentialNumberGenerator(5, 5, 0), carNames);

        game.playRounds(new PlayCount(1));
        List<String> firstPlaceCars = game.getFirstPlaceCars();

        assertThat(firstPlaceCars).containsExactly("pobi", "woni");
    }

    @Test
    void 모든_차가_같은_위치에_있으면_모두_일등() {
        List<String> carNames = List.of("pobi", "woni", "jun");
        RacingGame game = new RacingGame(fixedNumberGenerator(0), carNames);

        game.playRounds(new PlayCount(1));
        List<String> firstPlaceCars = game.getFirstPlaceCars();

        assertThat(firstPlaceCars).containsExactly("pobi", "woni", "jun");
    }
}
