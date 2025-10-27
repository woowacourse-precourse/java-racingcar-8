package racingcar.util;

public class ReadUtil {
    public static String[] splitNames(String cars) {
        if(cars.length() > 5 && !cars.contains(",")) {
            throw new  IllegalArgumentException("자동차 이름은 쉼표로 구분되어야 합니다.");
        }
        return cars.split(",");
    }

    public static int changeNumber(String attempt){
        try {
            return Integer.parseInt(attempt);
        } catch (NumberFormatException e) {
            throw new  IllegalArgumentException("숫자를 입력해 주세요");
        }
    }
}
