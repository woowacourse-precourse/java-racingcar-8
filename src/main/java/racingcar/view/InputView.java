package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.util.Validator;

public class InputView {
    public String[] readInput(){
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        String[] carNames = input.split(",");

        for(int i=0;i<carNames.length;i++){
            carNames[i] = carNames[i].trim();
            Validator.validateCarName(carNames[i]);
        }

        return carNames;
    }
}
