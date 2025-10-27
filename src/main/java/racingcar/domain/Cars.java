package racingcar.domain;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Cars {
    private final List<Car> values;

    private Cars(List<Car> values) {
        this.values = values;
    }

    // 이름 리스트^^로부터^^ Car객체 리스트 생성하는 메소드
    public static Cars from(List<String> names) {
        List<Car> cars = new ArrayList<>();
        for (String n : names) {
            cars.add(Car.of(n));
        }
        return new Cars(cars);
    }

    // 각 자동차별로 난수 생성하고, 전진여부 결정하는 메소드
    public void moveAll() {
        for (Car car : values) {
            int pick = Randoms.pickNumberInRange(0, 9);
            car.moveIfPickIsMovable(pick);
        }
    }

    // car.snapshot() 리스트로 반환하는 메소드
    public List<String> snapshots() {
        List<String> lines = new ArrayList<>();
        for (Car car : values) {
            lines.add(car.snapshot());
        }
        return lines;
    }

    // 가장 많이 전진한 자동차 이름(들) 쉼표로 이어 반환하는 메소드
    public String winnersJoined() {
        int max = values.stream()
                .map(Car::getPosition)
                .max(Comparator.naturalOrder())
                .orElse(0);
        return values.stream()
                .filter(c -> c.getPosition() == max)
                .map(Car::getName)
                .collect(Collectors.joining(", "));
    }

}
