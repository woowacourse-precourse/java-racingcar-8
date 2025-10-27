package racingcar;

import java.util.ArrayList;
import java.util.List;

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
        List<String> carNames = parseNamesInput(carNamesInput, DELIMITER);
        Race race = new Race(carNames, validator, numberGenerator);

        String roundsInput = inputView.askRounds();
        validator.validateRoundNumber(roundsInput);
        int roundNumber = Integer.parseInt(roundsInput);

        outputView.raceStart();
        for (int i = 0; i < roundNumber; i++) {
            race.doRound();
            List<CarDto> roundStatus = makeStatus(race.lineUp());
            outputView.showRoundResult(roundStatus);
        }

        outputView.showWinners(race.winners());
    }

    private List<String> parseNamesInput(String namesInput, String delimiter) {
        String[] split = namesInput.split(delimiter);
        List<String> processed = new ArrayList<>();
        for (String nameInput : split) {
            processed.add(nameInput.trim());
        }
        return processed;
    }

    private List<CarDto> makeStatus(List<Car> lineUp) {
        List<CarDto> roundStatus = new ArrayList<>();
        for (Car car : lineUp) {
            CarDto status = new CarDto(car.name(), car.position());
            roundStatus.add(status);
        }
        return roundStatus;
    }
}
