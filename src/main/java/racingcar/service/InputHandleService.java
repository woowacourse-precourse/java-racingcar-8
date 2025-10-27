package racingcar.service;

import java.util.ArrayList;
import java.util.List;

import racingcar.model.Car;

public class InputHandleService {
	
	public static int parseAndValidateTryCount(String stringTryCount) {
		try {
			int tryCount = Integer.parseInt(stringTryCount);
			
			if(tryCount <= 0) {
				throw new IllegalArgumentException("시도 횟수는 0번 이상이어야 합니다.");
			}
			
			return tryCount;
			
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("시도 횟수는 숫자만 입력해야합니다.");
		}
	}
	
	public static List<Car> parseAndValidateCars(String stringNames) {
        if (stringNames == null || stringNames.isBlank()) {
            throw new IllegalArgumentException("자동차 이름을 입력해야 합니다.");
        }

        String[] names = stringNames.split(",");
        List<Car> cars = new ArrayList<>();

        for (String rawName : names) {
            String name = rawName.trim();
            validateName(name);
            cars.add(new Car(name));
        }

        return cars;
    }

    private static void validateName(String name) {
        if (name.isBlank()) {
            throw new IllegalArgumentException("자동차 이름이 비어 있습니다.");
        }
        if (name.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하여야 합니다.");
        }
    }

}
