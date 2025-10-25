package racingcar;

import java.util.ArrayList;
import java.util.List;
import racingcar.consoleIO.ConsoleOutputUtils;
import racingcar.enums.Hint;

public class LeaderBoard {

    private StringBuilder raceStatus;

    LeaderBoard() {
        raceStatus = new StringBuilder();
    }

    public void getRaceStatus(Racers racers) {

        racers.getCars().forEach(car -> {
            raceStatus.append(car.getName()).append(" : ");
            raceStatus.append("-".repeat(car.getPosition()));
            raceStatus.append("\n");
        });
        raceStatus.append("\n");
    }

    public List<String> getWinnerNames(Racers racers) {
        List<String> winners = new ArrayList<>();

        addNamesIfWinner(winners, racers);

        return winners;
    }

    private static void addNamesIfWinner(List<String> winners, Racers racers) {
        
        int winPosition = racers.getCars().stream().mapToInt(Car::getPosition).max().getAsInt();

        racers.getCars().stream()
                .filter(car -> car.getPosition() == winPosition)
                .map(Car::getName)
                .forEach(winners::add);
    }

    public void showRaceHistory() {
        ConsoleOutputUtils.printWithHint(
                Hint.PRINT_EXECUTE_RESULT,
                raceStatus.toString());
    }

    public void showWinner(Racers racers) {
        ConsoleOutputUtils.printWithHint(
                Hint.PRINT_WINNERS,
                String.join(", ", getWinnerNames(racers)));
    }
}
