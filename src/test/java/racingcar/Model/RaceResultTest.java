package racingcar.Model;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class RaceResultTest {

    @Test
    void 모든_자동차가_출발선에있으면_예외발생(){
        Cars cars = new Cars(List.of("car1", "car2"));

        assertThatThrownBy(() -> new RaceResult(cars))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 모든_자동차가_동점일때(){
        Car car1 = new Car("car1");
        Car car2 = new Car("car2");
        Car car3 = new Car("car3");
        car1.increaseScore();
        car2.increaseScore();
        car3.increaseScore();
        Cars cars = new Cars(List.of("car1", "car2", "car3"));

        List<String> winners = cars.getWinnerList();

        assertThat(winners)
                .containsExactlyInAnyOrder("car1", "car2", "car3");
     }

}