package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.domain.Car;
import racingcar.domain.Cars;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class RacingGameService {
    // 라운드 1회 실행
    public void proceedRound(Cars cars) {
        List<Integer> numbers = new ArrayList<>();

        for (int i = 0; i < cars.asList().size(); i++) {
            int randomNumber = Randoms.pickNumberInRange(0, 9);
            numbers.add(randomNumber);
        }

        cars.moveAllWith(numbers);
    }

    // 우승자 계산
    public List<String> getWinners(Cars cars) {
        // 이동거리 최대값 찾기
        int max = cars.asList().stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        // 이동거리 최대값을 가지는 자동차 모두 반환
        return cars.asList().stream()
                .filter(car -> car.getPosition() == max)
                .map(Car::getName)
                .collect(Collectors.toList());
    }
}