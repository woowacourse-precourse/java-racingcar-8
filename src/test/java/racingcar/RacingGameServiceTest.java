package racingcar;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("RacingGameService 핵심 기능 테스트")
class RacingGameServiceTest {

    @Test
    @DisplayName("자동차 이름 리스트를 Car 객체로 변환해야 한다")
    void prepareCars_createsCarsSuccessfully() {
        RacingGameService service = new RacingGameService(new TestRandomGenerator(4));
        RacingCars racingCars = service.prepareCars(List.of("pobi", "woni", "jun"));

        assertThat(racingCars.asList())
                .extracting(Car::name)
                .containsExactly("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("모든 자동차가 시도 횟수만큼 이동 시도되어야 한다 (난수 >=4)")
    void play_allCarsMoveWhenRandomIsGreaterOrEqualTo4() {
        // 항상 4 이상 반환 → 모든 자동차 전진
        RacingGameService service = new RacingGameService(new TestRandomGenerator(9, 8, 4, 5));
        RacingCars racingCars = service.prepareCars(List.of("pobi", "woni"));
        OutputViewStub output = new OutputViewStub();

        service.play(3, racingCars, output); // 3회 시도
        assertThat(racingCars.asList())
                .allMatch(car -> car.position() == 3);
    }

    @Test
    @DisplayName("난수가 3 이하일 경우 이동하지 않아야 한다")
    void play_allCarsStopWhenRandomIsLessThan4() {
        // 항상 3 이하 반환 → 이동 안 함
        RacingGameService service = new RacingGameService(new TestRandomGenerator(0, 1, 2, 3));
        RacingCars racingCars = service.prepareCars(List.of("pobi", "woni"));
        OutputViewStub output = new OutputViewStub();

        service.play(5, racingCars, output);
        assertThat(racingCars.asList())
                .allMatch(car -> car.position() == 0);
    }

    @Test
    @DisplayName("최종 우승자가 올바르게 결정되어야 한다")
    void play_shouldDetermineWinnersCorrectly() {
        // pobi는 계속 전진(5 이상), woni는 멈춤(0)
        RacingGameService service = new RacingGameService(new TestRandomGenerator(9, 9, 9, 1, 1, 1));
        RacingCars racingCars = service.prepareCars(List.of("pobi", "woni"));
        OutputViewStub output = new OutputViewStub();

        service.play(3, racingCars, output);
        List<Car> winners = racingCars.findWinners();

        assertThat(winners).extracting(Car::name).containsExactly("pobi");
    }

    static class TestRandomGenerator implements RandomNumberGenerator {
        private final int[] numbers;
        private int index = 0;

        TestRandomGenerator(int... numbers) {
            this.numbers = numbers;
        }

        @Override
        public int next0to9() {
            int value = numbers[index % numbers.length];
            index++;
            return value;
        }
    }

    static class OutputViewStub extends OutputView {
        private final StringBuilder captured = new StringBuilder();

        @Override
        public void printRound(RacingCars racingCars) {
            for (Car car : racingCars.asList()) {
                captured.append(car.name())
                        .append(":")
                        .append("-".repeat(car.position()))
                        .append("\n");
            }
        }

        public String getCaptured() {
            return captured.toString();
        }
    }
}
