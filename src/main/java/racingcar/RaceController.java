package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 자동차 경주의 로직을 제어합니다.
 * <p>
 * 사용자 입력을 검증하고 레이스 수행 후 우승자를 반환합니다.
 */
public class RaceController {

    /**
     * 입력값을 받아 레이싱 게임을 수행합니다.
     * <p>
     * 입력 검증, 시도 횟수만큼의 전진, 각 시도별 출력, 최종 우승자 반환을 순차적으로 수행합니다.
     *
     * @param carNamesInput 경주할 자동차 이름 (쉼표로 구분).
     * @param tryCountInput 시도할 횟수 (숫자 문자열).
     * @return 쉼표로 구분된 최종 우승자 이름 문자열.
     * @throws IllegalArgumentException 사용자 입력이 유효하지 않을 경우.
     */
    public String race(String carNamesInput, String tryCountInput) {

        int tryCount = validateInput(carNamesInput, tryCountInput);

        List<String> carNames = List.of(carNamesInput.split(","));
        Map<String, List<String>> carProgresses = new HashMap<>();

        for (String carName : carNames) {
            carProgresses.put(carName, new ArrayList<>());
        }

        for (int i=0; i<tryCount; i++) {
            for (String carName : carNames) {
                moveCar(carProgresses.get(carName));
            }

            printProgresses(carNames, carProgresses);
        }

        return findWinners(carProgresses);
    }

    /**
     * 자동차 이름과 시도 횟수 입력의 유효성을 검증하고, 정수로 변환한 시도 횟수를 반환합니다.
     *
     * @param carNamesInput 검증할 자동차 이름 문자열.
     * @param tryCountInput 검증할 시도 횟수 문자열.
     * @return 검증에 통과해 정수로 변환된 시도 횟수.
     * @throws IllegalArgumentException 자동차 이름과 시도 횟수의 입력 형식이 유효하지 않을 경우.
     */
    private int validateInput(String carNamesInput, String tryCountInput) {

        int tryCount;
        String requiredFormat = "^([a-zA-Z0-9]{1,5}(,[a-zA-Z0-9]{1,5})+)$";

        boolean isValidFormat = carNamesInput.matches(requiredFormat);
        if (!isValidFormat) {
            throw new IllegalArgumentException();
        }

        try {
            tryCount = Integer.parseInt(tryCountInput);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }

        if (tryCount <= 0) {
            throw new IllegalArgumentException();
        }

        return tryCount;
    }

    /**
     * 가장 많이 전진한 자동차를 찾아 우승자로 반환합니다.
     *
     * @param carProgresses 자동차 이름과 전진 상태가 저장된 맵.
     * @return 쉼표로 구분된 우승자 이름 문자열.
     */
    private String findWinners(Map<String, List<String>> carProgresses) {

        int maxSize = carProgresses.values().stream()
                .mapToInt(List::size)
                .max()
                .orElse(0);

        List<String> winners = carProgresses.entrySet().stream()
                .filter(entry -> entry.getValue().size() == maxSize)
                .map(Map.Entry::getKey)
                .toList();

        return String.join(",", winners);
    }

    /**
     * 모든 자동차 전진 상태를 콘솔에 출력합니다.
     *
     * @param carNames 입력 시 순서를 저장한 자동차 이름 리스트.
     * @param carProgresses 현재 전진 상태가 저장된 맵.
     */
    private void printProgresses(List<String> carNames, Map<String, List<String>> carProgresses) {

        System.out.println("실행 결과");

        for (String carName : carNames) {
            List<String> progress = carProgresses.get(carName);
            String printFormat = String.join("", progress);

            System.out.println(carName + " : " + printFormat);
        }
    }

    /**
     * 0에서 9 사이의 무작위 숫자를 생성하여 4 이상일 경우 자동차를 전진시킵니다.
     * <p>
     * 전진 조건이 만족되면, 인자로 받은 리스트에 "-"를 추가합니다.
     *
     * @param eachCarProgress 해당 자동차의 전진 상태를 기록하는 리스트.
     */
    public void moveCar(List<String> eachCarProgress) {

        int randomNumber = Randoms.pickNumberInRange(0, 9);

        if(randomNumber >= 4) {
            eachCarProgress.add("-");
        }
    }
}
