package racingcar.validator;

import java.util.List;

public class CarNameValidator {

    private static final int MAX_NAME_LENGTH = 5;

    
    public static void validate(List<String> carNames) {
        for(String carName : carNames){
            validateCarName(carName);
        }
    }
    
    public static void validateCarName(String carName) {
        if(carName.length() > MAX_NAME_LENGTH){
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
        if(carName.trim().isEmpty()){
            throw new IllegalArgumentException("자동차 이름은 빈 값일 수 없습니다.");
        }
    }
    
}
