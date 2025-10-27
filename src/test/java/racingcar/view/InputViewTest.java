package racingcar.view;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.Cars;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputViewTest extends NsTest {
    
    @Test
    @DisplayName("정상적인 자동차 이름을 입력받을 수 있다")
    void readValidCarNames() {
        assertSimpleTest(() -> {
            // given
            run("pobi,woni,jun");
            
            // when
            InputView inputView = new InputView();
            Cars cars = inputView.readCarNames();
            
            // then
            assertThat(cars.size()).isEqualTo(3);
            assertThat(cars.get(0).getName().getName()).isEqualTo("pobi");
            assertThat(cars.get(1).getName().getName()).isEqualTo("woni");
            assertThat(cars.get(2).getName().getName()).isEqualTo("jun");
        });
    }
    
    @Test
    @DisplayName("공백이 포함된 자동차 이름을 처리할 수 있다")
    void readCarNamesWithWhitespace() {
        assertSimpleTest(() -> {
            // given
            run(" pobi , woni , jun ");
            
            // when
            InputView inputView = new InputView();
            Cars cars = inputView.readCarNames();
            
            // then
            assertThat(cars.size()).isEqualTo(3);
            assertThat(cars.get(0).getName().getName()).isEqualTo("pobi");
            assertThat(cars.get(1).getName().getName()).isEqualTo("woni");
            assertThat(cars.get(2).getName().getName()).isEqualTo("jun");
        });
    }
    
    @Test
    @DisplayName("빈 자동차 이름은 예외를 발생시킨다")
    void throwExceptionForEmptyCarNames() {
        assertSimpleTest(() -> {
            // given
            run("");
            
            // when & then
            InputView inputView = new InputView();
            assertThatThrownBy(() -> inputView.readCarNames())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("자동차 이름을 입력해주세요.");
        });
    }
    
    @Test
    @DisplayName("중복된 자동차 이름은 예외를 발생시킨다")
    void throwExceptionForDuplicateCarNames() {
        assertSimpleTest(() -> {
            // given
            run("pobi,pobi");
            
            // when & then
            InputView inputView = new InputView();
            assertThatThrownBy(() -> inputView.readCarNames())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("자동차 이름은 중복될 수 없습니다.");
        });
    }
    
    @Test
    @DisplayName("정상적인 시도 횟수를 입력받을 수 있다")
    void readValidRounds() {
        assertSimpleTest(() -> {
            // given
            run("5");
            
            // when
            InputView inputView = new InputView();
            int rounds = inputView.readRounds();
            
            // then
            assertThat(rounds).isEqualTo(5);
        });
    }
    
    @Test
    @DisplayName("공백이 포함된 시도 횟수를 처리할 수 있다")
    void readRoundsWithWhitespace() {
        assertSimpleTest(() -> {
            // given
            run(" 3 ");
            
            // when
            InputView inputView = new InputView();
            int rounds = inputView.readRounds();
            
            // then
            assertThat(rounds).isEqualTo(3);
        });
    }
    
    @Test
    @DisplayName("빈 시도 횟수는 예외를 발생시킨다")
    void throwExceptionForEmptyRounds() {
        assertSimpleTest(() -> {
            // given
            run("");
            
            // when & then
            InputView inputView = new InputView();
            assertThatThrownBy(() -> inputView.readRounds())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("시도 횟수를 입력해주세요.");
        });
    }
    
    @Test
    @DisplayName("숫자가 아닌 시도 횟수는 예외를 발생시킨다")
    void throwExceptionForNonNumericRounds() {
        assertSimpleTest(() -> {
            // given
            run("abc");
            
            // when & then
            InputView inputView = new InputView();
            assertThatThrownBy(() -> inputView.readRounds())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("시도 횟수는 숫자여야 합니다.");
        });
    }
    
    @Test
    @DisplayName("0 이하의 시도 횟수는 예외를 발생시킨다")
    void throwExceptionForInvalidRounds() {
        assertSimpleTest(() -> {
            // given
            run("0");
            
            // when & then
            InputView inputView = new InputView();
            assertThatThrownBy(() -> inputView.readRounds())
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("시도 횟수는 1 이상이어야 합니다.");
        });
    }
    
    @Override
    public void runMain() {
        // 테스트용 메인 메서드
    }
}
