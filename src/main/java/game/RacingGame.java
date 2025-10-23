package game;

import racingcar.ioprocessor.InputHandler;
import racingcar.movestrategy.MovingStrategy;
import racingcar.racingcar.RacingCar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame implements Game<RacingCar> {

    private final MovingStrategy moveStrategy;
    private final InputHandler inputHandler;

    public RacingGame(MovingStrategy moveStrategy, InputHandler inputHandler) {
        this.moveStrategy = moveStrategy;
        this.inputHandler = inputHandler;
    }

    @Override
    public void execute() {
        String[] names = inputHandler.read("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)").split(",");
        List<RacingCar> racingCars = generatePlayers(names);

        int raceCnt = Integer.parseInt(inputHandler.read("시도할 횟수는 몇 회인가요?"));
        for (int i = 0; i < raceCnt; i++) {
            for (RacingCar racingCar : racingCars) {
                racingCar.move();
                printMoveCnt(racingCar);
            }
            System.out.println();
        }
        List<String> winnerNames = getWinnerNames(racingCars);
        printWinners(winnerNames);
    }

    @Override
    public List<String> getWinnerNames(List<RacingCar> players) {
        int maxMoveCnt = players.stream()
                .mapToInt(RacingCar::getMoveCnt)
                .max()
                .orElseThrow(() -> new IllegalArgumentException("no element in players"));
        return players.stream()
                .filter(car -> car.getMoveCnt() == maxMoveCnt)
                .map(RacingCar::getName)
                .toList();
    }

    @Override
    public List<RacingCar> generatePlayers(String[] names) {
        List<RacingCar> racingCars = new ArrayList<>();
        for (String name : names) {
            racingCars.add(new RacingCar(name, moveStrategy));
        }
        return racingCars;
    }

    private void printMoveCnt(RacingCar racingCar) {
        System.out.print(racingCar.getName() + ": ");
        for (int i = 0; i < racingCar.getMoveCnt(); i++) {
            System.out.print('-');
        }
        System.out.println();
    }

    private void printWinners(List<String> winnerNames) {
        System.out.print("최종 우승자 : ");
        for (String winnerName : winnerNames.subList(0, winnerNames.size() - 1)) {
            System.out.print(winnerName + ", ");
        }
        System.out.println(winnerNames.get(winnerNames.size() - 1));
    }

}
