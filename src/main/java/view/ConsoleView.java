package view;

import camp.nextstep.edu.missionutils.Console;
import domain.Car;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ConsoleView {

    private static final String CAR_INPUT_MESSAGE
            = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String TRY_INPUT_MESSAGE = "시도할 횟수는 몇 회인가요?";
    private static final String WINNER_MESSAGE = "최종 우승자 : ";

    public List<String> inputCarNames() {
        System.out.println(CAR_INPUT_MESSAGE);
        String carInput = Console.readLine();
        return Arrays.stream(carInput.split(","))
                .map(String::trim)
                .collect(Collectors.toList());
    }

    public int inputTryCount() {
        System.out.println(TRY_INPUT_MESSAGE);
        return Integer.parseInt(Console.readLine());
    }

    public void printRaceResult(List<Car> cars) {
        for (Car car : cars) {
            System.out.println(car + " : " + car.getDistance());
        }
        System.out.println();
    }

    public void printWinners(List<String> winners) {
        String winnerLine = String.join(", ", winners);
        System.out.println(WINNER_MESSAGE + winnerLine);
    }

    public void printErrorMessage(Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
}
