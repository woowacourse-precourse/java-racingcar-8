package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.view.dto.CarRaceInputEntered;

/**
 * '자동차 경주' 게임의 입력 화면을 정의한다.
 */
public abstract class CarRaceInputView {
    private static final String NAMES_OF_CAR_RACE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String NUMBER_OF_ATTEMPTS =  "시도할 횟수는 몇 회인가요?";

    /**
     * '자동차 경주' 게임에서 경주할 자동차 이름과 시도할 횟수를 입력 받는다.
     * @return 자동차 이름과 시도 횟수를 CarRaceEntered 객체에 저장하여 반환
     */
    public static CarRaceInputEntered getInputOfCarRace() {
        System.out.println(NAMES_OF_CAR_RACE);
        String namesOfCarRaceEntered = Console.readLine();

        System.out.println(NUMBER_OF_ATTEMPTS);
        int numberOfAttemptsEntered = Integer.parseInt(Console.readLine());
        System.out.println();

        return new CarRaceInputEntered(namesOfCarRaceEntered, numberOfAttemptsEntered);
    }
}
