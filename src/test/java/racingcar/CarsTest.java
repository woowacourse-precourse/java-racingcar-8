package racingcar;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import racingcar.model.Cars;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class CarsTest {
    
    @Test
    @DisplayName("자동차 목록을 생성할 수 있다")
    void createCars() {
        // given
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        
        // when
        Cars cars = Cars.from(names);
        
        // then
        assertThat(cars.getCars()).hasSize(3);
    }
    
    @Test
    @DisplayName("중복된 자동차 이름이 있으면 예외가 발생한다")
    void duplicateNames() {
        List<String> names = Arrays.asList("pobi", "woni", "pobi");
        
        assertThatThrownBy(() -> Cars.from(names))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("중복");
    }
    
    @Test
    @DisplayName("모든 자동차가 이동한다")
    void moveAll() {
        List<String> names = Arrays.asList("pobi", "woni");
        Cars cars = Cars.from(names);
        List<Integer> randomValues = Arrays.asList(5, 3);
        
        cars.moveAll(randomValues);
        
        assertThat(cars.getCars().get(0).getPosition()).isEqualTo(1);
        assertThat(cars.getCars().get(1).getPosition()).isEqualTo(0);
    }
    
    @Test
    @DisplayName("무작위 값의 개수가 자동차 개수와 다르면 예외가 발생한다")
    void invalidRandomValuesSize() {
        List<String> names = Arrays.asList("pobi", "woni");
        Cars cars = Cars.from(names);
        List<Integer> randomValues = Arrays.asList(5);
        
        assertThatThrownBy(() -> cars.moveAll(randomValues))
                .isInstanceOf(IllegalArgumentException.class);
    }
    
    @Test
    @DisplayName("최대 위치를 찾을 수 있다")
    void getMaxPosition() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        Cars cars = Cars.from(names);
        cars.moveAll(Arrays.asList(5, 6, 3));
        cars.moveAll(Arrays.asList(5, 3, 5));
        
        int maxPosition = cars.getMaxPosition();
        
        assertThat(maxPosition).isEqualTo(2);
    }
    
    @Test
    @DisplayName("우승자를 찾을 수 있다 - 단독 우승")
    void getSingleWinner() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        Cars cars = Cars.from(names);
        cars.moveAll(Arrays.asList(5, 3, 3));
        
        List<String> winners = cars.getWinners();
        
        assertThat(winners).containsExactly("pobi");
    }
    
    @Test
    @DisplayName("우승자를 찾을 수 있다 - 공동 우승")
    void getMultipleWinners() {
        List<String> names = Arrays.asList("pobi", "woni", "jun");
        Cars cars = Cars.from(names);
        cars.moveAll(Arrays.asList(5, 5, 3));
        
        List<String> winners = cars.getWinners();
        
        assertThat(winners).containsExactly("pobi", "woni");
    }
}