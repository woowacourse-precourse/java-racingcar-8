package racingcar.view;

import java.util.List;

public class InputView {
    private static final String INPUT_CAR_MESSAGE = "경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)";

    public String inputCarNames() {
        String carNames = "";
        try {
            System.out.println(INPUT_CAR_MESSAGE);
            carNames = System.console().readLine();
            //검증 로직
        }
        catch(IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
        return carNames;
    }
}
