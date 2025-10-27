package racingcar;

public class Application {
    public static void main(String[] args) {
        RaceCommand raceCommand = InputView.inputString();

        RaceService raceService = new RaceService();
        RaceResult raceResult = raceService.race(raceCommand);
    }
}
