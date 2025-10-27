package racingcar.domain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import racingcar.dto.CarDto;
import racingcar.view.InputView;

public class Cars {

    private static final String DUPLICATE_CAR_NAME_MESSAGE = "자동차 이름은 중복될 수 없습니다.";

    private final List<Car> cars;

    public Cars(String carNamesInput) {
        List<String> nameStrings = splitCarNames(carNamesInput);
        List<Name> names = createNameObjects(nameStrings);
        validateDuplicateNames(names);
        this.cars = createCarsFromNames(names);
    }

    // 입력받은 문자열을 쉼표 기준으로 분리합니다.
    private List<String> splitCarNames(String carNamesInput) {
        String delimiter = InputView.CAR_NAME_DELIMITER;
        String[] parts = carNamesInput.split(delimiter);
        return Arrays.asList(parts);
    }

    private List<Name> createNameObjects(List<String> nameStrings) {
        List<Name> names = new ArrayList<>();
        for (String nameString : nameStrings) {
            String trimmedName = nameString.trim();
            names.add(new Name(trimmedName));
        }
        return names;
    }

    // 중복 이름을 확인합니다.
    private void validateDuplicateNames(List<Name> names) {
        Set<Name> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException(DUPLICATE_CAR_NAME_MESSAGE);
        }
    }

    // 이름 목록으로 Car 객체 리스트를 생성합니다.
    private List<Car> createCarsFromNames(List<Name> names) {
        List<Car> newCars = new ArrayList<>();
        for (Name name : names) {
            newCars.add(new Car(name));
        }
        return newCars;
    }

    // 모든 자동차를 이동시킵니다.
    public void moveAll() {
        for (Car car : this.cars) {
            car.move();
        }
    }

    public List<CarDto> getCarSnapshots() {
        List<CarDto> dtos = new ArrayList<>();
        for (Car car : this.cars) {
            dtos.add(car.toDto());
        }
        return dtos;
    }

    //우승자 이름 목록을 반환합니다.
    public List<String> findWinners() {
        Position maxPosition = findMaxPosition();
        return findWinnersAt(maxPosition);
    }

    //현재 자동차들 중 가장 높은 위치 값을 찾습니다.
    private Position findMaxPosition() {
        Position maxPosition = new Position(Integer.MIN_VALUE);
        for (Car car : this.cars) {
            maxPosition = car.getMaxPosition(maxPosition);
        }
        return maxPosition;
    }

    // 최대 위치에 도달한 자동차들의 이름 목록을 반환합니다
    private List<String> findWinnersAt(Position maxPosition) {
        List<String> winnerNames = new ArrayList<>();
        for (Car car : this.cars) {
            addWinnerIfAtMaxPosition(car, maxPosition, winnerNames);
        }
        return winnerNames;
    }

    //findWinnersAt의 loop 본문
    private void addWinnerIfAtMaxPosition(Car car, Position maxPosition, List<String> winnerNames) {
        if (car.isAtSamePosition(maxPosition)) {
            String name = car.getNameAsString();
            winnerNames.add(name);
        }
    }
}
