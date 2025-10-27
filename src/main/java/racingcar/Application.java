package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class Application {
    private static final int MAX_CAR_NAME_LENGTH = 5;
    private static final String CAR_NAME_DELIMITER = ",";
    
    public static void main(String[] args) {
        try {
            String carNamesInput = getCarNamesInput();
            List<String> carNames = parseCarNames(carNamesInput);
            validateCarNames(carNames);
            
            System.out.println("입력된 자동차 이름들: " + carNames);
        } catch (IllegalArgumentException e) {
            System.out.println("오류: " + e.getMessage());
        }
    }
    
    private static String getCarNamesInput() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        return Console.readLine();
    }
    
    private static List<String> parseCarNames(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("자동차 이름을 입력해주세요.");
        }
        
        return Arrays.asList(input.split(CAR_NAME_DELIMITER));
    }
    
    private static void validateCarNames(List<String> carNames) {
        for (String carName : carNames) {
            validateSingleCarName(carName.trim());
        }
    }
    
    private static void validateSingleCarName(String carName) {
        if (carName.isEmpty()) {
            throw new IllegalArgumentException("자동차 이름은 빈 문자열일 수 없습니다.");
        }
        
        if (carName.length() > MAX_CAR_NAME_LENGTH) {
            throw new IllegalArgumentException(
                String.format("자동차 이름은 %d자 이하여야 합니다. 입력된 이름: %s", 
                    MAX_CAR_NAME_LENGTH, carName)
            );
        }
    }
}