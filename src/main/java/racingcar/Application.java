package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Application {
    private static final int MAX_CAR_NAME_LENGTH = 5;
    private static final String CAR_NAME_DELIMITER = ",";
    private static final int MIN_ATTEMPT_COUNT = 1;
    
    public static void main(String[] args) {
        try {
            List<String> carNames = getAndValidateCarNames();
            int attemptCount = getAndValidateAttemptCount();
            
            List<Car> cars = createCars(carNames);
            RacingGame racingGame = new RacingGame(cars, attemptCount);
            
            racingGame.startGame();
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
    
    private static String getAttemptCountInput() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        return Console.readLine();
    }
    
    private static int parseAttemptCount(String input) {
        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("시도 횟수를 입력해주세요.");
        }
        
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("시도 횟수는 숫자여야 합니다. 입력된 값: " + input);
        }
    }
    
    private static void validateAttemptCount(int attemptCount) {
        if (attemptCount < MIN_ATTEMPT_COUNT) {
            throw new IllegalArgumentException(
                String.format("시도 횟수는 %d 이상이어야 합니다. 입력된 값: %d", 
                    MIN_ATTEMPT_COUNT, attemptCount)
            );
        }
    }
    
    private static List<Car> createCars(List<String> carNames) {
        List<Car> cars = new ArrayList<>();
        for (String carName : carNames) {
            cars.add(new Car(carName.trim()));
        }
        return cars;
    }
    
    private static List<String> getAndValidateCarNames() {
        String carNamesInput = getCarNamesInput();
        List<String> carNames = parseCarNames(carNamesInput);
        validateCarNames(carNames);
        return carNames;
    }
    
    private static int getAndValidateAttemptCount() {
        String attemptCountInput = getAttemptCountInput();
        int attemptCount = parseAttemptCount(attemptCountInput);
        validateAttemptCount(attemptCount);
        return attemptCount;
    }
}