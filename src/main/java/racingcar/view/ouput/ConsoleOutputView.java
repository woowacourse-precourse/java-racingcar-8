package racingcar.view.ouput;

import racingcar.domain.Car;
import racingcar.domain.Cars;

public class ConsoleOutputView {
    private static final String START_MESSAGE = "실행 결과";
    private static final String END_MESSAGE = "최종 우승자 :";

    public void printStartMessage() {
        System.out.println(START_MESSAGE);
    }

    public void printRoundResult(Cars cars) {
        for (Car car : cars.getCars()) {
            System.out.println(formatCarProgress(car));
        }
        System.out.println();
    }

    public void printFinalResult(Cars cars, int maxStepValue) {
        String winners = cars.getCars().stream()
                .filter(car -> car.getStep() == maxStepValue)
                .map(Car::getName)
                .reduce((a, b) -> a + ", " + b)
                .orElse("");

        System.out.println(END_MESSAGE + " " + winners);
    }

    private String formatCarProgress(Car car) {
        return car.getName() + " : " + "-".repeat(car.getStep());
    }
}