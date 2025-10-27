package racingcar.domain;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertRandomNumberInRangeTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarsTest extends NsTest {
    
    @Test
    @DisplayName("자동차 목록을 생성할 수 있다")
    void createCars() {
        // given
        List<Car> carList = Arrays.asList(
                new Car(new CarName("pobi")),
                new Car(new CarName("woni"))
        );
        
        // when
        Cars cars = new Cars(carList);
        
        // then
        assertThat(cars.size()).isEqualTo(2);
        assertThat(cars.get(0).getName().getName()).isEqualTo("pobi");
        assertThat(cars.get(1).getName().getName()).isEqualTo("woni");
    }
    
    @Test
    @DisplayName("빈 자동차 목록은 예외를 발생시킨다")
    void throwExceptionForEmptyCars() {
        // when & then
        assertThatThrownBy(() -> new Cars(Arrays.asList()))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 목록은 비어있을 수 없습니다.");
    }
    
    @Test
    @DisplayName("null 자동차 목록은 예외를 발생시킨다")
    void throwExceptionForNullCars() {
        // when & then
        assertThatThrownBy(() -> new Cars(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 목록은 비어있을 수 없습니다.");
    }
    
    @Test
    @DisplayName("중복된 이름의 자동차는 예외를 발생시킨다")
    void throwExceptionForDuplicateNames() {
        // given
        List<Car> carList = Arrays.asList(
                new Car(new CarName("pobi")),
                new Car(new CarName("pobi"))
        );
        
        // when & then
        assertThatThrownBy(() -> new Cars(carList))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("자동차 이름은 중복될 수 없습니다.");
    }
    
    @Test
    @DisplayName("모든 자동차를 이동시킬 수 있다")
    void moveAllCars() {
        assertRandomNumberInRangeTest(
            () -> {
                // given
                List<Car> carList = Arrays.asList(
                        new Car(new CarName("pobi")),
                        new Car(new CarName("woni"))
                );
                Cars cars = new Cars(carList);
                
                // when
                cars.moveAll();
                
                // then
                assertThat(cars.get(0).getPosition()).isEqualTo(1);
                assertThat(cars.get(1).getPosition()).isEqualTo(1);
            },
            4, 4
        );
    }
    
    @Test
    @DisplayName("우승자를 찾을 수 있다")
    void findWinners() {
        // given
        List<Car> carList = Arrays.asList(
                new Car(new CarName("pobi"), 3),
                new Car(new CarName("woni"), 2),
                new Car(new CarName("jun"), 3)
        );
        Cars cars = new Cars(carList);
        
        // when
        List<Car> winners = cars.getWinners();
        
        // then
        assertThat(winners).hasSize(2);
        assertThat(winners.get(0).getName().getName()).isEqualTo("pobi");
        assertThat(winners.get(1).getName().getName()).isEqualTo("jun");
    }
    
    @Test
    @DisplayName("단독 우승자를 찾을 수 있다")
    void findSingleWinner() {
        // given
        List<Car> carList = Arrays.asList(
                new Car(new CarName("pobi"), 3),
                new Car(new CarName("woni"), 2),
                new Car(new CarName("jun"), 1)
        );
        Cars cars = new Cars(carList);
        
        // when
        List<Car> winners = cars.getWinners();
        
        // then
        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).getName().getName()).isEqualTo("pobi");
    }
    
    @Test
    @DisplayName("모든 자동차가 같은 위치에 있으면 모두 우승자다")
    void allCarsAreWinnersWhenSamePosition() {
        // given
        List<Car> carList = Arrays.asList(
                new Car(new CarName("pobi"), 0),
                new Car(new CarName("woni"), 0),
                new Car(new CarName("jun"), 0)
        );
        Cars cars = new Cars(carList);
        
        // when
        List<Car> winners = cars.getWinners();
        
        // then
        assertThat(winners).hasSize(3);
    }
    
    @Test
    @DisplayName("toString은 모든 자동차의 상태를 반환한다")
    void toStringReturnsAllCarsStatus() {
        // given
        List<Car> carList = Arrays.asList(
                new Car(new CarName("pobi"), 2),
                new Car(new CarName("woni"), 1)
        );
        Cars cars = new Cars(carList);
        
        // when
        String result = cars.toString();
        
        // then
        assertThat(result).contains("pobi : --");
        assertThat(result).contains("woni : -");
    }
    
    @Override
    public void runMain() {
        // 테스트용 메인 메서드
    }
}
