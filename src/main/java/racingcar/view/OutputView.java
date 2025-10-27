package racingcar.view;

import racingcar.model.Car;
import racingcar.util.Constants;

public class OutputView {

    public void printResultText(){
        System.out.println(Constants.RACE_RESULT_MESSAGE.get());
    }

    public void printCarForward(Car car){
        System.out.print(car.getName() + Constants.NAME_RESULT_SEPARATOR);
        System.out.println(Constants.MOVEMENT_SIGN.get().repeat(car.getMoveNumber()));
    }

    public void printNewline(){
        System.out.println();
    }
}
