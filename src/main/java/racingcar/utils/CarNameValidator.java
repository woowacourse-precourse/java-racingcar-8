package racingcar.utils;

public class CarNameValidator {

    public static void validate(String carName) {
        if(carName == null || carName.isBlank()) {
            throw new IllegalArgumentException("자동차 이름은 비어 있을 수 없습니다.");
        }

        if(carName.length() > 5){
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니당");
        }
    }


}
