package racingcar.validator;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import racingcar.model.Car;
import racingcar.errorCode.Errorcode;

/**
 * 자동차 이름과 실행 횟수의 유효성을 검증한다.
 */
public class RacingCarInputValidator {

    /**
     * 입력받은 자동차 이름이 유효한지 검증하는 함수
     * @param nameList 경주할 자동차 이름들
     * @return 자동차 이름을 쉼표(,)로 구분하여 ArrayList 반환
     */
    public List<Car> nameValidate(String nameList) {
        Set<String> uniqueNames = new HashSet<>();

        return Arrays.stream(nameList.split(","))
                .map(String::trim)
                .peek(name -> {
                    if (name.isEmpty() || name.length() > 5) {
                        throw new IllegalArgumentException(Errorcode.INVALID_CAR_NAME_LENGTH.getMessage());
                    }
                    if (!uniqueNames.add(name)) {
                        throw new IllegalArgumentException(Errorcode.DUPLICATE_CAR_NAME.getMessage());
                    }
                })
                .map(Car::new)
                .collect(Collectors.toList());
    }

    /**
     * 입력받은 시도할 횟수가 유효한지 검증하는 함수
     * @param tryCount 입력받은 시도할 횟수
     * @return 시도할 정수 횟수 반환
     */
    public int numberValidate(String tryCount) {
        try {
            int number = Integer.parseInt(tryCount);
            if (number < 0) {
                throw new IllegalArgumentException(Errorcode.INVALID_INPUT.getMessage());
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(Errorcode.INVALID_INPUT.getMessage());
        }
    }
}
