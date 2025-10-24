package racingcar.view;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import racingcar.model.Car;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest extends NsTest {

    private OutputView outputView;

    @BeforeEach
    void setUp() {
        outputView = new OutputView();
    }

    /**
     * 테스트를 위해 Car 클래스를 상속받아
     * getPositionDisplay() 메서드를 오버라이드한 가짜 Car 클래스입니다.
     */
    private static class FakeCar extends Car {
        private final String fixedDisplayString;

        public FakeCar(String name, String fixedDisplayString) {
            super(name);
            this.fixedDisplayString = fixedDisplayString;
        }

        @Override
        public String getPositionDisplay() {
            return this.fixedDisplayString;
        }
    }


    @Test
    void 게임시작() {
        // when
        outputView.printGameStart();

        // then
        assertThat(output()).isEqualTo("실행 결과");
    }

    @Test
    void 라운드_출력() {
        // given
        // Mockito.mock() 대신, 위에서 정의한 FakeCar 인스턴스를 생성합니다.
        Car car1 = new FakeCar("pobi", "pobi : -");
        Car car2 = new FakeCar("woni", "woni : --");

        List<Car> cars = List.of(car1, car2);

        // when
        outputView.printRoundResult(cars);

        // then
        String expectedOutput = "pobi : -" + System.lineSeparator() + "woni : --";
        assertThat(output()).isEqualTo(expectedOutput);
    }

    @Test
    void 단일_우승자() {
        // given
        List<String> winners = List.of("pobi");

        // when
        outputView.printWinners(winners);

        // then
        assertThat(output()).isEqualTo("최종 우승자 : pobi");
    }

    @Test
    void 복수_우승자() {
        // given
        List<String> winners = List.of("pobi", "woni", "jun");

        // when
        outputView.printWinners(winners);

        // then
        assertThat(output()).isEqualTo("최종 우승자 : pobi, woni, jun");
    }

    @Override
    protected void runMain() {
    }
}
