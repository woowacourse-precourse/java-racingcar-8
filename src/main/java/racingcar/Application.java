package racingcar;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
    }

    // 1. 자동차 이름 입력
    private static List<String> registerRacingCar(String carName) {

        String[] names = carName.split(",");
        List<String> carNames = new ArrayList<>();

        for (String name : names) {
            String trimmedName = name.trim();
            validateCarName(trimmedName, carNames);
            carNames.add(trimmedName);
        }

        return carNames;
    }

    // 1-1. 자동차 이름 검증
    private static void validateCarName(String carName, List<String> registeredCars) {
        if (carName == null || carName.isEmpty()) {
            throw new IllegalArgumentException("빈 이름은 허용되지 않습니다.");
        }

        if (carName.length() > 5) {
            throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
        }

        if (registeredCars.contains(carName)) {
            throw new IllegalArgumentException("중복된 자동차 이름은 허용되지 않습니다.");
        }
    }

}
