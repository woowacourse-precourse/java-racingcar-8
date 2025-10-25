package racingcar.server.service;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import racingcar.server.domain.Car;
import racingcar.server.domain.Position;
import racingcar.server.port.out.CarDao;
import racingcar.server.port.out.CarRepository;

class CarServiceTest {

    private CarRepository carRepository;
    private CarService carService;

    @BeforeEach
    void setUp() {
        // CarRepository의 Mock 객체 생성
        carRepository = new TestCarRepository(new HashMap<>());
        // 테스트할 CarService 인스턴스 생성 (Mock 객체를 주입)
        carService = new CarService(carRepository);

        List<Car> carsToSave = List.of(
                new Car("pobi", new Position(1)),
                new Car("woni", new Position(2))
        );
        carService.save(carsToSave);
    }

    @Test
    @DisplayName("차량 목록 저장 테스트")
    void save() {

        List<Car> result = carService.findAll();

        assertThat(result).hasSize(2);
    }

    @Test
    @DisplayName("전체 차량 목록 조회 테스트")
    void findAll() {
        List<Car> foundCars = carService.findAll();

        assertThat(foundCars).hasSize(2);
        assertThat(foundCars).extracting("name").containsExactly("pobi", "woni");
        assertThat(foundCars).extracting("positionValue").containsExactly(1, 2);
    }

    @Test
    @DisplayName("우승자 목록 조회 테스트 (단독 우승)")
    void getWinners_single_winner() {

        List<Car> winners = carService.getWinners();

        assertThat(winners).hasSize(1);
        assertThat(winners).extracting("name").containsExactly("woni");
    }

    @Test
    @DisplayName("우승자 목록 조회 테스트 (공동 우승)")
    void getWinners_multiple_winners() {
        List<Car> carsToSave = List.of(
                new Car("jun", new Position(2))
        );
        carService.save(carsToSave);
        List<Car> winners = carService.getWinners();

        assertThat(winners).hasSize(2);
        assertThat(winners).extracting("name").containsExactlyInAnyOrder("woni", "jun");
    }

    @Test
    @DisplayName("저장 목록이 없으면, 비어있게 나온다")
    void getWinners_no_cars() {
        carRepository = new TestCarRepository(new HashMap<>());
        carService = new CarService(carRepository);

        List<Car> winners = carService.getWinners();

        assertThat(winners).isEmpty();
    }
}

class TestCarRepository implements CarRepository {
    private final Map<String, CarDao> dataBase;

    TestCarRepository(Map<String, CarDao> dataBase) {
        this.dataBase = dataBase;
    }

    @Override
    public void save(List<CarDao> cars) {
        cars.forEach(car -> dataBase.put(car.getName(), car));
    }

    @Override
    public List<CarDao> findAll() {
        return List.copyOf(dataBase.values());
    }
}