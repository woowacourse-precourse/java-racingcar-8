package racingcar;

public class Application {
    public static void main(String[] args) {
        InputSplitter inputSplitter = new InputSplitter();
        ResultFormatter resultFormatter = new ResultFormatter();
        InputValidator inputValidator = new InputValidator();
        RacingCar racingCar = new RacingCar(inputSplitter, inputValidator,resultFormatter);

        racingCar.execute();
    }
}
