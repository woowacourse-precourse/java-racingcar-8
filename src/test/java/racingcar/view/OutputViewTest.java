package racingcar.view;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Car;
import racingcar.domain.CarName;
import racingcar.domain.Cars;
import racingcar.domain.RaceResult;

import java.util.Arrays;
import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class OutputViewTest extends NsTest {
    
    @Test
    @DisplayName("결과 헤더를 출력할 수 있다")
    void printResultHeader() {
        assertSimpleTest(() -> {
            // given
            OutputView outputView = new OutputView();
            
            // when
            outputView.printResultHeader();
            
            // then
            assertThat(output()).contains("실행 결과");
        });
    }
    
    @Test
    @DisplayName("라운드 결과를 출력할 수 있다")
    void printRoundResult() {
        assertSimpleTest(() -> {
            // given
            List<Car> carList = Arrays.asList(
                    new Car(new CarName("pobi"), 2),
                    new Car(new CarName("woni"), 1)
            );
            Cars cars = new Cars(carList);
            OutputView outputView = new OutputView();
            
            // when
            outputView.printRoundResult(cars);
            
            // then
            assertThat(output()).contains("pobi : --");
            assertThat(output()).contains("woni : -");
        });
    }
    
    @Test
    @DisplayName("최종 결과를 출력할 수 있다")
    void printFinalResult() {
        assertSimpleTest(() -> {
            // given
            List<Car> winners = Arrays.asList(
                    new Car(new CarName("pobi"), 3),
                    new Car(new CarName("jun"), 3)
            );
            RaceResult result = new RaceResult(winners);
            OutputView outputView = new OutputView();
            
            // when
            outputView.printFinalResult(result);
            
            // then
            assertThat(output()).contains("최종 우승자 : pobi, jun");
        });
    }
    
    @Test
    @DisplayName("단독 우승자 결과를 출력할 수 있다")
    void printSingleWinnerResult() {
        assertSimpleTest(() -> {
            // given
            List<Car> winners = Arrays.asList(new Car(new CarName("pobi"), 3));
            RaceResult result = new RaceResult(winners);
            OutputView outputView = new OutputView();
            
            // when
            outputView.printFinalResult(result);
            
            // then
            assertThat(output()).contains("최종 우승자 : pobi");
        });
    }
    
    @Override
    public void runMain() {
        // 테스트용 메인 메서드
    }
}
