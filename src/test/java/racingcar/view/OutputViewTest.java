package racingcar.view;

import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;
import racingcar.Application;
import racingcar.domain.Car;

class OutputViewTest extends NsTest {
    private static final int MOVING_FORWARD = 4;
    private static final int STOP = 3;

    private final OutputView outputView = new OutputView();

    @Test
    void 라운드_결과_헤드_메시지_출력_테스트() {
        outputView.printRoundResultHeader();

        assertThat(output()).contains("실행 결과");
    }

    @Test
    void 자동차들의_현재_위치_출력_테스ㅌ() {
        Car car1 = new Car("pobi");
        Car car2 = new Car("woni");
        Car car3 = new Car("jun");

        car1.move(MOVING_FORWARD);
        car1.move(MOVING_FORWARD);
        car2.move(MOVING_FORWARD);
        car3.move(STOP);
        
        List<Car> carList = Arrays.asList(car1, car2, car3);
        
        outputView.printRoundResult(carList);
        
        String output = output();
        assertThat(output).contains("pobi : --");
        assertThat(output).contains("woni : -");
        assertThat(output).contains("jun :");
    }

    @Test
    void 우승자가_한_명일_때_출력_테스트() {
        List<String> winners = Arrays.asList("pobi");
        
        outputView.printWinners(winners);
        
        assertThat(output()).isEqualTo("최종 우승자 : pobi");
    }

    @Test
    void 우승자가_여러_명일_때_출력_테스트() {
        List<String> winners = Arrays.asList("pobi", "woni", "jun");
        
        outputView.printWinners(winners);
        
        assertThat(output()).isEqualTo("최종 우승자 : pobi, woni, jun");
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
