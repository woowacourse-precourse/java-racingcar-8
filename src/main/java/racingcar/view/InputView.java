package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

/*
 * 사용자 입력을 담당하는 View 클래스
 * - 자동차 이름과 이동 횟수를 입력받아 컨트롤러에 전달
 */
public class InputView {

    public String readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }

    public String readMoveCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String moveCount = Console.readLine();
        Console.close();
        return moveCount;
    }
}
