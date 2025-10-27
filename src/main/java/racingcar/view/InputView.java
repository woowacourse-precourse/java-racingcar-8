package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    /**
     * 자동차 이름 요청 및 입력받은 문자열을 그대로 반환
     * @return 사용자가 입력한 자동차 이름 문자열 (ex. "pobi,woni,jun")
     */
    public String getCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    /**
     * 시도 횟수 입력을 요청 및 입력받은 문자열을 그대로 반환
     * @return 사용자가 입력한 시도 횟수 문자열 (ex. "5")
     */
    public String getTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }
}
