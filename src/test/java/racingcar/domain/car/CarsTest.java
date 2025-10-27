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

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.function.IntSupplier;

import static org.assertj.core.api.Assertions.*;


class CarsTest {
    private static final IntSupplier ALWAYS_MOVE_FIXED_5 = () -> 5;
    private static final MovePolicy MOVE_POLICY = new ThresholdMovePolicy();
    private static final Parser<List<Name>> NAME_PARSER = new CarNamesParser();
    private static final int START = 4;
    private static final int STOP = 3;


    private static Cars carsOf(String csv) {
        return Cars.fromNames(NAME_PARSER.parse(csv));
    }

    private static RaceResult runRace(Cars cars, int turns, IntSupplier supplier) {
        RaceExecutor ex = new RaceExecutor(turns);
        Race race = new Race(cars, MOVE_POLICY, ex);
        return race.run(supplier);
    }

    private static void assertThatLastRaceMoveCounts(RaceResult raceResult, int... expected) {
        assertThat(raceResult.snapshots().getLast())
                .extracting(Snapshot::moveCount)
                .containsExactly(createMoveCount(expected));
    }

    private static void assertThatLastPlaceNames(RaceResult raceResult, String... expected) {
        List<Snapshot> lastSnapshots = raceResult.snapshots().getLast();
        MoveCount minMoveCount = findMinMoveCount(lastSnapshots);
        assertThat(lastSnapshots)
                .filteredOn(x -> x.moveCount().equals(minMoveCount))
                .extracting(Snapshot::name)
                .containsExactly(createName(expected));

    }

    private static void assertThatWinnersNames(RaceResult raceResult, String... expected) {
        assertThat(raceResult.winners())
                .containsExactly(createName(expected));

    }

    private static MoveCount findMinMoveCount(List<Snapshot> snapshots) {
        return snapshots.stream()
                .map(Snapshot::moveCount)
                .min(Comparator.naturalOrder())
                .orElseGet(MoveCount::zero);
    }


    private static MoveCount[] createMoveCount(int... args) {
        return Arrays.stream(args)
                .mapToObj(MoveCount::of)
                .toArray(MoveCount[]::new);
    }

    private static Name[] createName(String... args) {
        return Arrays.stream(args)
                .map(Name::new)
                .toArray(Name[]::new);
    }

    @Test
    @DisplayName("중복이_있을_경우")
    void 중복된_이름이_있을_경우() {
        assertThatThrownBy(() -> carsOf("pobi,woni,jun,pobi"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessages.CAR_NAME_DUPLICATE_ERROR.formatObject());
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 3, 5})
    @DisplayName("전진_스냅샷_테스트")
    void 전진_스냅샷_테스트(int n) {
        // give
        Cars cars = carsOf("pobi,woni,jun");

        // when
        RaceResult raceResult = runRace(cars, n, ALWAYS_MOVE_FIXED_5);

        // then
        assertThat(cars.snapshot()).allSatisfy(s -> assertThat(s.moveCount().getCount()).isEqualTo(n));
        assertThatWinnersNames(raceResult, "pobi", "woni", "jun");
    }

    @Test
    @DisplayName("특정_자동차_전진_테스트")
    void 특정_자동차_전진_테스트() {
        // give
        Cars cars = carsOf("pobi,woni,jun");
        IntSupplier moveGenerator = new ArrayPatternSupplier(STOP, START, STOP);

        // when
        RaceResult raceResult = runRace(cars, 5, moveGenerator);

        // then
        assertThatLastRaceMoveCounts(raceResult, 0, 5, 0);
        assertThatWinnersNames(raceResult, "woni");

    }

    @Test
    @DisplayName("특정_자동차_전진_테스트_V2")
    void 특정_자동차_전진_테스트_V2() {
        // give
        Cars cars = carsOf("pobi,woni,jun");
        IntSupplier moveGenerator = new GraphPatternSupplier(new int[][]{{STOP, START, STOP},
                {STOP, STOP, STOP},
                {STOP, STOP, START}}
        );
        // when
        RaceResult raceResult = runRace(cars, 3, moveGenerator);

        // then
        assertThatLastRaceMoveCounts(raceResult, 0, 1, 1);
        assertThatWinnersNames(raceResult, "woni", "jun");
    }

    @Test
    @DisplayName("특정_자동차_전진_테스트_V3")
    void 특정_자동차_전진_테스트_V3() {
        // give
        Cars cars = carsOf("pobi,woni,jun");
        IntSupplier moveGenerator = new GraphPatternSupplier(new int[][]{{START, STOP, START},
                {START, START, START},
                {STOP, START, START},
                {START, STOP, START},
                {START, STOP, START}});

        // when
        RaceResult raceResult = runRace(cars, 5, moveGenerator);

        // then
        assertThatLastRaceMoveCounts(raceResult, 4, 2, 5);
        assertThatLastPlaceNames(raceResult, "woni");
        assertThatWinnersNames(raceResult, "jun");
    }

    /**
     * 일차원 MoveGenerator 를 구현
     * Car = [pobi,woni,jun]
     * RaceExecutor = 3
     * MoveGenerator = [STOP, START, STOP] 호출시 열 단위로 반복
     *
     * output = [pobi: 0, woni:3, jun:0]
     */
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

    /**
     * 이차원 MoveGenerator 를 구현
     * Car = [pobi,woni,jun]
     * RaceExecutor = 3
     * MoveGenerator = [[STOP, START, STOP],  호출시 행 단위로 반복
     * [STOP, STOP, STOP],
     * [STOP, STOP, START]]
     *
     * output = [pobi: 0, woni: 1, jun: 1]
     */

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
