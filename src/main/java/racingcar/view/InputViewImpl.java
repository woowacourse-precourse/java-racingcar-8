package racingcar.view;

import camp.nextstep.edu.missionutils.Console;

public class InputViewImpl implements InputView{
    private static final String PROMPT_CAR_NAME = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";
    private static final String PROMPT_TRY_COUNT = "시도할 횟수는 몇 회인가요?";
    @Override
    public String readCarNames() {
        System.out.println(PROMPT_CAR_NAME);
        return Console.readLine();
    }

    @Override
    public String readTryCount() {
        System.out.println(PROMPT_TRY_COUNT);
        try{
            return Console.readLine();
        }finally {
            Console.close();
        }
    }
}
