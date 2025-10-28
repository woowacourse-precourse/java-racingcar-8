package racingcar.adapter;

import racingcar.application.required.RaceProgressPort;
import racingcar.domain.Car;

import java.util.List;

public class ConsoleOutputHandler implements RaceProgressPort {

    @Override
    public void onRaceStart() {
        System.out.println("\n실행 결과");
    }

    @Override
    public void onRaceProgress(List<Car> snapshot) {
        for (Car car : snapshot) {
            System.out.println(car.getName() + " : " + "-".repeat(car.getPosition()));
        }
        System.out.println();
    }

    @Override
    public void onRaceFinished(List<Car> finalSnapshot) {
        int maxPosition = finalSnapshot.stream()
                .mapToInt(Car::getPosition)
                .max()
                .orElseThrow();

        List<String> winners = finalSnapshot.stream()
                .filter(car -> car.getPosition() == maxPosition)
                .map(Car::getName)
                .toList();

        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }
}
