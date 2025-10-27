package racingcar.validator;

import java.util.List;

public class GameValidate {

    private static final int MIN_CARS_NUMBER = 2;

    public static void validateCarLength(List<String> carNameList){
        if(carNameList.size() < MIN_CARS_NUMBER){
            throw new IllegalArgumentException("참가자는 최소" + MIN_CARS_NUMBER + "명 입니다.");
        }
    }
}
