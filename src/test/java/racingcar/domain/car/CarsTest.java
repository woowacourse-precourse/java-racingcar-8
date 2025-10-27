package racingcar.domain.car;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.name.Name;
import racingcar.domain.name.Names;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class CarsTest {
    
    @Test
    @DisplayName("Cars 생성 테스트")
    void createCarsSuccess() {
        Names names = new Names(Arrays.asList(
                new Name("pobi"),
                new Name("woni"),
                new Name("jun")
        ));

        Cars cars = Cars.from(names);

        assertThat(cars.getCars())
                .extracting(car -> car.getName().getValue())
                .containsExactly("pobi", "woni", "jun");
    }
    

    
    @Test
    @DisplayName("findWinners 테스트")
    void findWinners() {
        List<Car> carList = Arrays.asList(
                new Car(new Name("pobi"), new Position(3)),
                new Car(new Name("woni"), new Position(1)),
                new Car(new Name("jun"), new Position(2))
        );
        Cars cars = new Cars(carList);
        
        List<Car> winners = cars.findWinners();
        
        assertThat(winners).hasSize(1);
        assertThat(winners.get(0).getName().getValue()).isEqualTo("pobi");
    }
}