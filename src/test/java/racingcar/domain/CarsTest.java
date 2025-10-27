package racingcar.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("Cars 컬렉션 테스트")
public class CarsTest {

    // 테스트용 팩토리
    private static Cars carsOf(String... names) {
        return new Cars(List.of(names));
    }

    // 점수를 원하는 값으로 맞추기: move(4)면 전진 -> N번 호출
    private static void setScore(Car car, int score) {
        for (int i = 0; i < score; i++) {
            car.move(4);
        }
    }

    @Nested
    @DisplayName("생성/구성")
    class Construction {

        @Test
        @DisplayName("이름 리스트로 Cars를 만들면 내부 Car 이름들이 동일한 순서로 생성된다")
        void createCarsFromNames() {
            Cars cars = carsOf("pobi", "woni", "jun");

            List<String> names = cars.getCars().stream()
                    .map(Car::getName)
                    .toList();

            assertThat(names).containsExactly("pobi", "woni", "jun");
        }
    }

    @Nested
    @DisplayName("우승자 계산(getWinners)")
    class Winners {

        @Test
        @DisplayName("단독 우승자면 해당 이름만 반환한다")
        void singleWinner() {
            Cars cars = carsOf("pobi", "woni", "jun");
            List<Car> list = cars.getCars();

            setScore(list.get(0), 1); // pobi
            setScore(list.get(1), 2); // woni
            setScore(list.get(2), 3); // jun

            assertThat(cars.getWinners()).isEqualTo("jun");
        }

        @Test
        @DisplayName("공동 우승이면 쉼표+공백으로 연결해 입력 순서를 유지한다")
        void multipleWinner() {
            Cars cars = carsOf("pobi", "woni", "jun");
            List<Car> list = cars.getCars();

            setScore(list.get(0), 5); // pobi
            setScore(list.get(1), 4); // woni
            setScore(list.get(2), 5); // jun

            assertThat(cars.getWinners()).isEqualTo("pobi, jun");
        }

    }
}
