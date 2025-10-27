package racingcar.io;

import static racingcar.errorCode.Errorcode.INVALID_INPUT;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;
import racingcar.model.Car;
import racingcar.validator.RacingCarInputValidator;

/**
 * 경주할 자동차 이름과 시도할 횟수를 입력받는 클래스
 */
public class RacingCarReader {
    private List<Car> carList;
    private int tryCount = 0;
    private final RacingCarInputValidator racingCarInputValidator;

    public RacingCarReader(RacingCarInputValidator racingCarInputValidator) {
        this.racingCarInputValidator = racingCarInputValidator;
    }

    /**
     * 경주할 자동차 이름과 시도할 횟수를 입력받는 함수
     */
    public void read() {
        try {
            System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
            carList = racingCarInputValidator.nameValidate(Console.readLine());
            System.out.println("시도할 횟수는 몇 회인가요?");
            tryCount = racingCarInputValidator.numberValidate(Console.readLine());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(String.valueOf(INVALID_INPUT.getMessage()));
        }
    }

    public List<Car> getCarList() {
        return carList;
    }

    public int getTryCount() {
        return tryCount;
    }
}
