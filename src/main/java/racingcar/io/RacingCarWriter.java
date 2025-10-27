package racingcar.io;

import java.util.List;
import java.util.stream.Collectors;
import racingcar.model.Car;

/**
 * 우승한 자동차 이름과 시도할 횟수를 출력하는 클래스
 */
public class RacingCarWriter {
    /**
     * 실행 결과 출력 시작 함수
     */
    public void startOutput() {
        System.out.println("실행 결과");
    }

    /**
     * 각각의 시도에서 중간 결과 출력
     * @param currentResult 자동차 이름과 자동차가 현재까지 전진한 횟수이 저장됨
     */
    public void currentResults(List<Car> currentResult) {
        for(Car car : currentResult) {
            System.out.print(car.getName() + " : ");
            System.out.println("-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    /**
     * 모든 시도가 끝난 후 최종 결과를 출력하는 함수
     * @param result 자동차 이름과 자동차가 최종 전진한 횟수가 저장된 Car 타입의 리스트
     */
    public void winnerWrite(List<Car> result) {
        final int maxValue = result.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElse(0);

        List<String> winnerNames = result.stream()
                .filter(car -> car.getPosition() == maxValue)
                .map(Car::getName)
                .collect(Collectors.toList());

        System.out.print("최종 우승자 : ");
        System.out.println(String.join(", ", winnerNames));
    }
}
