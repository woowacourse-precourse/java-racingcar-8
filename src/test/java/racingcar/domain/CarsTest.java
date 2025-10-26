package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.domain.exception.DuplicateCarNameException;
import racingcar.domain.exception.EmptyCarListException;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

class CarsTest {
    @Test
    @DisplayName("유효한 자동차 리스트로 Cars 객체가 정상적으로 생성된다")
    void createCars_success() {
        List<Car> carList = List.of(new Car("pobi"), new Car("woni"), new Car("jun"));
        Cars cars = new Cars(carList);

        assertThat(cars.getCars()).hasSize(3);
        assertThat(cars.getCars().get(0).getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("자동차 리스트가 비어있으면 EmptyCarListException이 발생한다")
    void createCars_withEmptyList_throwsException() {
        assertThatThrownBy(() -> new Cars(List.of()))
                .isInstanceOf(EmptyCarListException.class)
                .hasMessageContaining("자동차 목록이 비어 있을 수 없습니다.");
    }

    @Test
    @DisplayName("자동차 리스트가 null이면 EmptyCarListException이 발생한다")
    void createCars_withNullList_throwsException() {
        assertThatThrownBy(() -> new Cars(null))
                .isInstanceOf(EmptyCarListException.class);
    }

    @Test
    @DisplayName("자동차 이름이 중복되면 DuplicateCarNameException이 발생한다")
    void createCars_withDuplicateNames_throwsException() {
        List<Car> carList = List.of(
                new Car("pobi"),
                new Car("woni"),
                new Car("pobi")
        );

        assertThatThrownBy(() -> new Cars(carList))
                .isInstanceOf(DuplicateCarNameException.class)
                .hasMessageContaining("자동차 이름이 중복될 수 없습니다.");
    }

    @Test
    @DisplayName("Cars 내부 리스트는 불변 리스트로 감싸져 있어 수정 시 UnsupportedOperationException이 발생한다")
    void getCars_returnsUnmodifiableList() {
        List<Car> carList = new ArrayList<>();
        carList.add(new Car("pobi"));
        carList.add(new Car("woni"));

        Cars cars = new Cars(carList);
        List<Car> carsList = cars.getCars();

        assertThatThrownBy(() -> carsList.add(new Car("jun")))
                .isInstanceOf(UnsupportedOperationException.class);
    }
}