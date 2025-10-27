package racingcar;

public class Controller {
    private static final String DELIMITER = ",";

    private final InputView inputView;
    private final OutputView outputView;
    private final Validator validator;
    private final NumberGenerator numberGenerator;

    public Controller(InputView inputView, OutputView outputView, Validator validator,
                      NumberGenerator numberGenerator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.validator = validator;
        this.numberGenerator = numberGenerator;
    }

    public void doRace() {
        String carNamesInput = inputView.askName();
        String[] carNames = parseNamesInput(carNamesInput, DELIMITER);
        Race race = new Race(carNames, validator, numberGenerator);

        String roundsInput = inputView.askRounds();
        validator.validateRoundNumber(roundsInput);
        int roundNumber = Integer.parseInt(roundsInput);

        outputView.raceStart();
        for (int i = 0; i < roundNumber; i++) {
            race.doRound();
            outputView.showRoundResult(race.lineUp());
        }

        outputView.showWinners(race.winners());
    }

    private String[] parseNamesInput(String namesInput, String delimiter) {
        return namesInput.split(delimiter);
    }
}
