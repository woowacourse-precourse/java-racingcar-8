package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import racingcar.domain.race.Race;
import racingcar.domain.race.RaceResult;
import racingcar.domain.race.Snapshot;
import racingcar.domain.race.RaceExecutor;
import racingcar.interfaces.adapter.inbound.parse.CarNamesParser;
import racingcar.interfaces.adapter.inbound.parse.Parser;
import racingcar.interfaces.adapter.outbound.ErrorMessages;

import java.util.Comparator;
import java.util.List;
import java.util.function.IntSupplier;

import static org.assertj.core.api.Assertions.*;


class CarsTest {
    private static final IntSupplier ALWAYS_MOVE_FIXED_5 = () -> 5;
    private static final MovePolicy MOVE_POLICY = new ThresholdMovePolicy();
    private static final Parser<List<Name>> nameParser = new CarNamesParser();
    private static final int START = 4;
    private static final int STOP = 3;


    @Test
    @DisplayName("중복이_있을_경우")
    void 중복된_이름이_있을_경우() {
        // give
        List<Name> carsData = nameParser.parse("pobi,woni,jun,pobi");

        // then
        assertThatThrownBy(() -> Cars.fromNames(carsData))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.CAR_NAME_DUPLICATE_ERROR.formatObject());
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5})
    @DisplayName("전진_스냅샷_테스트")
    void 전진_스냅샷_테스트(int n) {
        // give
        Cars cars = Cars.fromNames(nameParser.parse("pobi,woni,jun"));
        RaceExecutor raceExecutor = new RaceExecutor(n);
        Race race = new Race(cars, MOVE_POLICY, raceExecutor);

        // when
        race.run(ALWAYS_MOVE_FIXED_5);

        // then
        assertThat(cars.snapshot()).allSatisfy(s -> assertThat(s.moveCount().getCount()).isEqualTo(n));
        assertThat(cars.winners()).isEqualTo(List.of(new Name("pobi"), new Name("woni"), new Name("jun")));
    }

    @Test
    @DisplayName("특정_자동차_전진_테스트")
    void 특정_자동차_전진_테스트() {
        // give
        Cars cars = Cars.fromNames(nameParser.parse("pobi,woni,jun"));
        RaceExecutor raceExecutor = new RaceExecutor(5);
        IntSupplier moveGenerator = new ArrayPatternSupplier(STOP, START, STOP);
        Race race = new Race(cars, MOVE_POLICY, raceExecutor);

        // when
        race.run(moveGenerator);
        List<Integer> actual = cars.snapshot().stream()
                .map(Snapshot::moveCount)
                .map(MoveCount::getCount)
                .toList();

        // then
        assertThat(actual).isEqualTo(List.of(0, 5, 0));
        assertThat(cars.winners()).isEqualTo(List.of(new Name("woni")));

    }

    @Test
    @DisplayName("특정_자동차_전진_테스트_V2")
    void 특정_자동차_전진_테스트_V2() {
        // give
        Cars cars = Cars.fromNames(nameParser.parse("pobi,woni,jun"));
        RaceExecutor raceExecutor = new RaceExecutor(3);
        IntSupplier moveGenerator = new GraphPatternSupplier(new int[][]{{STOP, START, STOP},
                                                                            {STOP, STOP, STOP},
                                                                            {STOP, STOP, START}}
        );
        Race race = new Race(cars, MOVE_POLICY, raceExecutor);

        // when
        race.run(moveGenerator);
        List<Integer> actual = cars.snapshot().stream()
                .map(Snapshot::moveCount)
                .map(MoveCount::getCount)
                .toList();

        // then
        assertThat(actual).isEqualTo(List.of(0, 1, 1));
        assertThat(cars.winners()).isEqualTo(List.of(new Name("woni"), new Name("jun")));
    }

    @Test
    @DisplayName("특정_자동차_전진_테스트_V3")
    void 특정_자동차_전진_테스트_V3() {
        // give
        Cars cars = Cars.fromNames( nameParser.parse("pobi,woni,jun"));
        RaceExecutor raceExecutor = new RaceExecutor(5);
        IntSupplier moveGenerator = new GraphPatternSupplier(new int[][]{{START, STOP, START},
                                                                {START, START, START},
                                                                {STOP, START, START},
                                                                {START, STOP, START},
                                                                {START, STOP, START}});
        Race race = new Race(cars, MOVE_POLICY, raceExecutor);

        // when
        race.run(moveGenerator);
        List<Snapshot> snap = cars.snapshot();

        List<Integer> actual = snap.stream()
                .map(Snapshot::moveCount)
                .map(MoveCount::getCount)
                .toList();

        Name lastPlaceCarName = snap.stream()
                .min(Comparator.comparing(Snapshot::moveCount))
                .map(Snapshot::name)
                .get();

        // then
        assertThat(actual).isEqualTo(List.of(4, 2, 5));
        assertThat(lastPlaceCarName).isEqualTo(new Name("woni"));
        assertThat(cars.winners()).isEqualTo(List.of(new Name("jun")));
    }

    private static final class ArrayPatternSupplier implements IntSupplier {
        private final int[] moveSequence;
        private final int size;
        private int idx = 0;

        public ArrayPatternSupplier(int... args) {
            this.moveSequence = args;
            this.size = moveSequence.length;
        }

        @Override
        public int getAsInt() {
            return moveSequence[idx++ % size];
        }
    }

    private static final class GraphPatternSupplier implements IntSupplier {
        private final int[][] moveSequence;
        private final int size;
        private int rotateCount = 0;
        private int idx = 0;

        public GraphPatternSupplier(int[][] moveSequence) {
            this.moveSequence = moveSequence;
            this.size = moveSequence[0].length;
        }

        @Override
        public int getAsInt() {
            int ret = moveSequence[rotateCount][idx++ % size];
            increaseRotateCount();
            return ret;
        }

        private void increaseRotateCount() {
            if (idx % size == 0) {
                rotateCount = (rotateCount + 1) % moveSequence.length;
            }
        }
    }
}
