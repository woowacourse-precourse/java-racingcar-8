package racingcar;

import java.util.Comparator;
import java.util.List;

public class Cars {

    private final List<Car> carList;

    private Cars(List<Car> carList){
        this.carList = carList;
    }

    public static Cars getInstance(List<Car> carList){
        validationCarsNames(carList);
        return new Cars(carList);
    }

    // 검증 메소드
    // 중복 이름이 있는지 확인
    public static void validationCarsNames(List<Car> carList){
        long NameCount = carList.stream()
                .map(Car::getName)
                .distinct()
                .count();

        if (carList.size() != NameCount) {
            throw new IllegalArgumentException("자동차 이름은 중복될 수 없습니다!");
        }
    }

    public void move(MoveWay moveWay){
        carList.forEach(car -> car.move(moveWay));
    }

    // 우승자 찾기
    // 2명 이상일 경우 ,로 구분
    public List<Car> getWinners(){
        int max = findMaxPosition(carList);

        return carList.stream()
                .filter(car -> car.getPosition() == max)
                .toList();
    }

    // 가장 멀리간 포지션 찾기
    public int findMaxPosition(List<Car> carList){
        return carList.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);
    }

    public List<Car> getCarList(){
        return carList;
    }
}
