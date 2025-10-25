package racingcar.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Cars 클래스의 테스트 클래스
 * 여러 자동차 관리 기능을 테스트한다.
 */
class CarsTest {

    @Test
    @DisplayName("자동차 목록이 정상적으로 생성되어야 한다")
    void createCars_정상_케이스() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");

        // when
        Cars cars = new Cars(carNames);

        // then
        assertThat(cars.getCars()).hasSize(3);
        assertThat(cars.getCars().get(0).getName()).isEqualTo("pobi");
        assertThat(cars.getCars().get(1).getName()).isEqualTo("woni");
        assertThat(cars.getCars().get(2).getName()).isEqualTo("jun");
    }

    @Test
    @DisplayName("단일 자동차로 Cars를 생성할 수 있어야 한다")
    void createCars_단일_자동차() {
        // given
        List<String> carNames = Arrays.asList("pobi");

        // when
        Cars cars = new Cars(carNames);

        // then
        assertThat(cars.getCars()).hasSize(1);
        assertThat(cars.getCars().get(0).getName()).isEqualTo("pobi");
    }

    @Test
    @DisplayName("빈 자동차 목록으로 Cars를 생성할 수 있어야 한다")
    void createCars_빈_목록() {
        // given
        List<String> carNames = Arrays.asList();

        // when
        Cars cars = new Cars(carNames);

        // then
        assertThat(cars.getCars()).isEmpty();
    }

    @Test
    @DisplayName("모든 자동차가 전진을 시도할 수 있어야 한다")
    void tryMoveAll_전진_시도() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");
        Cars cars = new Cars(carNames);

        // when
        cars.tryMoveAll();

        // then
        // tryMoveAll() 호출 시 예외가 발생하지 않으면 성공
        // 실제 전진 여부는 랜덤에 따라 달라질 수 있음
    }

    @Test
    @DisplayName("여러 번 전진 시도할 수 있어야 한다")
    void tryMoveAll_여러_번_시도() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni");
        Cars cars = new Cars(carNames);

        // when
        cars.tryMoveAll();
        cars.tryMoveAll();
        cars.tryMoveAll();

        // then
        // 여러 번 tryMoveAll() 호출 시 예외가 발생하지 않으면 성공
    }

    @Test
    @DisplayName("자동차 위치 문자열을 올바르게 반환해야 한다")
    void getCarPositionStrings_정상_케이스() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni");
        Cars cars = new Cars(carNames);

        // when
        List<String> positionStrings = cars.getCarPositionStrings();

        // then
        assertThat(positionStrings).hasSize(2);
        assertThat(positionStrings.get(0)).isEqualTo("pobi : ");
        assertThat(positionStrings.get(1)).isEqualTo("woni : ");
    }

    @Test
    @DisplayName("빈 자동차 목록의 위치 문자열은 빈 목록이어야 한다")
    void getCarPositionStrings_빈_목록() {
        // given
        List<String> carNames = Arrays.asList();
        Cars cars = new Cars(carNames);

        // when
        List<String> positionStrings = cars.getCarPositionStrings();

        // then
        assertThat(positionStrings).isEmpty();
    }

    @Test
    @DisplayName("초기 상태에서 모든 자동차가 우승자여야 한다")
    void getWinners_초기_상태() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni", "jun");
        Cars cars = new Cars(carNames);

        // when
        List<String> winners = cars.getWinners();

        // then
        assertThat(winners).containsExactlyInAnyOrder("pobi", "woni", "jun");
    }

    @Test
    @DisplayName("빈 자동차 목록의 우승자는 빈 목록이어야 한다")
    void getWinners_빈_목록() {
        // given
        List<String> carNames = Arrays.asList();
        Cars cars = new Cars(carNames);

        // when
        List<String> winners = cars.getWinners();

        // then
        assertThat(winners).isEmpty();
    }

    @Test
    @DisplayName("단일 자동차의 우승자는 그 자동차여야 한다")
    void getWinners_단일_자동차() {
        // given
        List<String> carNames = Arrays.asList("pobi");
        Cars cars = new Cars(carNames);

        // when
        List<String> winners = cars.getWinners();

        // then
        assertThat(winners).containsExactly("pobi");
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 2, 3, 4, 5, 10})
    @DisplayName("다양한 수의 자동차로 Cars를 생성할 수 있어야 한다")
    void createCars_다양한_수(int carCount) {
        // given
        List<String> carNames = new ArrayList<>();
        for (int i = 0; i < carCount; i++) {
            carNames.add("car" + i);
        }

        // when
        Cars cars = new Cars(carNames);

        // then
        assertThat(cars.getCars()).hasSize(carCount);
    }

    @Test
    @DisplayName("자동차 목록을 조회할 수 있어야 한다")
    void getCars_정상_케이스() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni");
        Cars cars = new Cars(carNames);

        // when
        List<Car> carList = cars.getCars();

        // then
        assertThat(carList).hasSize(2);
        assertThat(carList.get(0).getName()).isEqualTo("pobi");
        assertThat(carList.get(1).getName()).isEqualTo("woni");
    }

    @Test
    @DisplayName("자동차 목록 조회 시 새로운 리스트를 반환해야 한다")
    void getCars_새로운_리스트_반환() {
        // given
        List<String> carNames = Arrays.asList("pobi", "woni");
        Cars cars = new Cars(carNames);

        // when
        List<Car> carList1 = cars.getCars();
        List<Car> carList2 = cars.getCars();

        // then
        assertThat(carList1).isNotSameAs(carList2);
        assertThat(carList1).hasSameSizeAs(carList2);
    }
}
