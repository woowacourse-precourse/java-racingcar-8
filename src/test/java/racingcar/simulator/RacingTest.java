package racingcar.simulator;

import org.junit.jupiter.api.Test;
import racingcar.domain.*;
import racingcar.io.Output;
import racingcar.view.OutputView;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RacingTest {

    /**
     * 테스트 용 : 항상 이동
     */
    static class AlwaysMoveStrategy implements MoveStrategy {
        @Override
        public boolean move() {
            return true;
        }
    }

    /**
     * 테스트 용 : 이동 안함
     */
    static class NeverMoveStrategy implements MoveStrategy {
        @Override
        public boolean move() {
            return false;
        }
    }

    /**
     * 콘솔 대신 메모리에 출력 내용을 저장하는 Output(Mock)
     */
    static class FakeOutput implements Output {
        private final StringBuilder buffer = new StringBuilder();
        @Override
        public void println(String text) {
            buffer.append(text).append("\n");
        }

        public String getContent() {
            return buffer.toString();
        }
    }

    /**
     * 포맷팅 대신 간단한 문자열만 반환하는 Fake OutputView
     */
    static class FakeOutputView extends OutputView {
        @Override
        public String startMessage() { return "[START]"; }

        @Override
        public String roundResult(RacingCars racingCars) {
            return "[ROUND]";
        }

        @Override
        public String winners(List<String> winners) {
            return "[WINNER]";
        }
    }

    @Test
    void 모든_자동차가_한번씩_이동한다() {
        // given
        List<String> names = List.of("pobi", "woni", "jun");
        RacingCars cars = new RacingCars(names);
        MoveStrategy strategy = new AlwaysMoveStrategy(); // 항상 이동
        FakeOutput output = new FakeOutput();
        FakeOutputView view = new FakeOutputView();

        Racing racing = new Racing(strategy, view, output);

        // when
        racing.race(cars, 1);

        // then
        for (Car car : cars.getCars()) {
            assertEquals(1, car.getPosition(), "모든 자동차가 1칸 이동해야 함");
        }

        // 출력 확인
        String printed = output.getContent();
        assertTrue(printed.contains("[START]"));
        assertTrue(printed.contains("[ROUND]"));
        assertTrue(printed.contains("[WINNER]"));
    }

    @Test
    void 이동하지_않는_전략이면_모든_자동차가_정지한다() {
        // given
        List<String> names = List.of("pobi", "woni");
        RacingCars cars = new RacingCars(names);
        MoveStrategy strategy = new NeverMoveStrategy();
        FakeOutput output = new FakeOutput();
        FakeOutputView view = new FakeOutputView();

        Racing racing = new Racing(strategy, view, output);

        // when
        racing.race(cars, 3);

        // then
        for (Car car : cars.getCars()) {
            assertEquals(0, car.getPosition(), "모든 자동차는 움직이지 않아야 함");
        }
    }
}
