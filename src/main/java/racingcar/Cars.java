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


}
