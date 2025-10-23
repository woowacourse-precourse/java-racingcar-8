package game;

import racingcar.ioprocessor.input.RacingGameInputProcessor;
import racingcar.ioprocessor.output.RacingGameOutputProcessor;
import racingcar.movestrategy.MovingStrategy;
import racingcar.racingcar.RacingCar;

import java.util.ArrayList;
import java.util.List;

public class RacingGame implements Game<RacingCar> {

    private final MovingStrategy movingStrategy;
    private final RacingGameInputProcessor inputProcessor;
    private final RacingGameOutputProcessor outputProcessor;

    public RacingGame(MovingStrategy moveStrategy,
                      RacingGameInputProcessor inputProcessor,
                      RacingGameOutputProcessor outputProcessor) {
        this.movingStrategy = moveStrategy;
        this.inputProcessor = inputProcessor;
        this.outputProcessor = outputProcessor;
    }

    @Override
    public void execute() {
        try {
            String[] names = inputProcessor.getNames();
            List<RacingCar> racingCars = generatePlayers(names);

            int raceCnt = inputProcessor.getRaceCnt();
            outputProcessor.printResultText();
            for (int i = 0; i < raceCnt; i++) {
                for (RacingCar racingCar : racingCars) {
                    racingCar.move();
                    outputProcessor.printMoveCnt(racingCar);
                }
                outputProcessor.println();
            }
            List<String> winnerNames = getWinnerNames(racingCars);
            outputProcessor.printWinners(winnerNames);
        } catch (Exception e) {
            throw new IllegalArgumentException("시스템 수행 도중 예기치 못한 예외 발생. 메시지 = " + e);
        }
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
            racingCars.add(new RacingCar(name, movingStrategy));
        }
        return racingCars;
    }

}
