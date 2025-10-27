package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class RaceResultTest {
    
    @Test
    @DisplayName("단독 우승자 결과를 생성할 수 있다")
    void createSingleWinnerResult() {
        // given
        Car winner = new Car(new CarName("pobi"), 3);
        List<Car> winners = Arrays.asList(winner);
        
        // when
        RaceResult result = new RaceResult(winners);
        
        // then
        assertThat(result.getWinners()).hasSize(1);
        assertThat(result.getWinnerNames()).isEqualTo("pobi");
        assertThat(result.hasSingleWinner()).isTrue();
        assertThat(result.hasMultipleWinners()).isFalse();
        assertThat(result.getWinnerCount()).isEqualTo(1);
    }
    
    @Test
    @DisplayName("공동 우승자 결과를 생성할 수 있다")
    void createMultipleWinnersResult() {
        // given
        List<Car> winners = Arrays.asList(
                new Car(new CarName("pobi"), 3),
                new Car(new CarName("jun"), 3)
        );
        
        // when
        RaceResult result = new RaceResult(winners);
        
        // then
        assertThat(result.getWinners()).hasSize(2);
        assertThat(result.getWinnerNames()).isEqualTo("pobi, jun");
        assertThat(result.hasSingleWinner()).isFalse();
        assertThat(result.hasMultipleWinners()).isTrue();
        assertThat(result.getWinnerCount()).isEqualTo(2);
    }
    
    @Test
    @DisplayName("3명 이상의 공동 우승자 결과를 생성할 수 있다")
    void createThreeWinnersResult() {
        // given
        List<Car> winners = Arrays.asList(
                new Car(new CarName("pobi"), 3),
                new Car(new CarName("woni"), 3),
                new Car(new CarName("jun"), 3)
        );
        
        // when
        RaceResult result = new RaceResult(winners);
        
        // then
        assertThat(result.getWinners()).hasSize(3);
        assertThat(result.getWinnerNames()).isEqualTo("pobi, woni, jun");
        assertThat(result.hasSingleWinner()).isFalse();
        assertThat(result.hasMultipleWinners()).isTrue();
        assertThat(result.getWinnerCount()).isEqualTo(3);
    }
    
    @Test
    @DisplayName("toString은 우승자 정보를 반환한다")
    void toStringReturnsWinnerInfo() {
        // given
        List<Car> winners = Arrays.asList(
                new Car(new CarName("pobi"), 3),
                new Car(new CarName("jun"), 3)
        );
        RaceResult result = new RaceResult(winners);
        
        // when
        String resultString = result.toString();
        
        // then
        assertThat(resultString).isEqualTo("최종 우승자 : pobi, jun");
    }
    
    @Test
    @DisplayName("단독 우승자의 toString은 한 명의 이름만 반환한다")
    void toStringForSingleWinner() {
        // given
        List<Car> winners = Arrays.asList(new Car(new CarName("pobi"), 3));
        RaceResult result = new RaceResult(winners);
        
        // when
        String resultString = result.toString();
        
        // then
        assertThat(resultString).isEqualTo("최종 우승자 : pobi");
    }
}
