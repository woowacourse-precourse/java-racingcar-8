package racingcar;

import racingcar.domain.RacingGame;
import racingcar.view.InputView;
import racingcar.view.OutputView;

public class Application {
    public static void main(String[] args) {
        try {
            InputView inputView = new InputView();
            OutputView outputView = new OutputView();
            
            RacingGame game = createRacingGame(inputView);
            playRacingGame(game, outputView);
            
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
    
    private static RacingGame createRacingGame(InputView inputView) {
        var cars = inputView.readCarNames();
        int rounds = inputView.readRounds();
        return new RacingGame(cars, rounds);
    }
    
    private static void playRacingGame(RacingGame game, OutputView outputView) {
        outputView.printResultHeader();
        
        while (game.hasNextRound()) {
            game.playNextRound();
            outputView.printRoundResult(game.getCars());
        }
        
        var result = game.getResult();
        outputView.printFinalResult(result);
    }
}
