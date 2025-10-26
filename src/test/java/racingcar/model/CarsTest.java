package racingcar.model;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.dto.CarStatementDTO;

import java.util.ArrayList;
import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CarsTest {
    @Test
    @DisplayName("문자열 리스트를 받아 객체 리스트로")
    void constructorTest() {
        String a = "pobi,woni,jun";
        List<String> b = List.of(a.split(","));

        Cars cars = new Cars(b);
        assertThat(cars.getCars().size()).isEqualTo(3);
    }

    @Test
    @DisplayName("경주 참여 자동차가 1대 이하일 때, 예외 처리")
    public void participantUnder1() {
        String a = "pobi";
        List<String> b = List.of(a.split(","));

        assertThatThrownBy(() -> new Cars(b))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차는 2대 이상");
    }

    @Test
    @DisplayName("각 자동차 모두 이동")
    public void moveAllCars() {
        String a = "pobi,woni,jun";
        List<String> b = List.of(a.split(","));

        Cars cars = new Cars(b);
        NumberGenerator c = new FakeNumber(List.of(3, 4, 4));
        cars.moveAll(c);
        List<Integer> distances = cars.getAllDistance();
        assertThat(distances).hasSize(3);
        assertThat(distances).containsExactly(0, 1, 1);
    }

    @Test
    @DisplayName("단일 우승자 결정하기")
    public void chooseWinner() {
        String a = "pobi,woni";
        List<String> b = List.of(a.split(","));
        Cars cars = new Cars(b);
        NumberGenerator c = new FakeNumber(List.of(3, 4));
        cars.moveAll(c);
        List<String> winners = cars.winner();
        assertThat(winners.get(0)).isEqualTo("woni");
    }

    @Test
    @DisplayName("공동 우승자 결정하기")
    public void chooseManyWinner() {
        String a = "pobi,woni,jun";
        List<String> b = List.of(a.split(","));
        Cars cars = new Cars(b);
        NumberGenerator c = new FakeNumber(List.of(3, 4, 4));
        cars.moveAll(c);
        List<String> winners = cars.winner();
        assertThat(winners).hasSize(2);
        assertThat(winners).containsExactlyInAnyOrder("woni", "jun");
    }

    @Test
    @DisplayName("시도 별 결과")
    public void currentStatement() {
        String a = "pobi,woni,jun";
        List<String> b = List.of(a.split(","));
        Cars cars = new Cars(b);
        NumberGenerator c = new FakeNumber(List.of(3, 4, 4));
        cars.moveAll(c);
        List<CarStatementDTO> statements = cars.getStatements();
        assertThat(statements).hasSize(3);
        assertThat(statements)
                .extracting(CarStatementDTO::name)
                .containsExactly("pobi", "woni", "jun");
        assertThat(statements)
                .extracting(CarStatementDTO::distance)
                .containsExactly(0, 1, 1);
    }

    @Test
    @DisplayName("자동차 중복 이름 예외처리")
    public void preventDuplicates() {
        String a = "pobi,pobi,jun";
        List<String> b = List.of(a.split(","));
        assertThatThrownBy(() -> new Cars(b))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("중복 이름 불가");
    }
}