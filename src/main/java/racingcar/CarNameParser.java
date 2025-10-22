package racingcar;

public class CarNameParser {
    private static final String DELIMITER = ",";

    public String[] parse(String carNames){
        return carNames.split(DELIMITER);
    }

}
