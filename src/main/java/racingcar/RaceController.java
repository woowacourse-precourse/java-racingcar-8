package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RaceController {
    public String race(String carNamesInput, String tryCountInput) {

        int tryCount;
        String requiredFormat = "^([a-zA-Z0-9]{1,5}(,[a-zA-Z0-9]{1,5})+)$";

        boolean isValidFormat = carNamesInput.matches(requiredFormat);
        if(!isValidFormat) {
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

        List<String> carNames = List.of(carNamesInput.split(","));
        Map<String, List<String>> carProgresses = new HashMap<>();

        for(String carName : carNames) {
            carProgresses.put(carName, new ArrayList<>());
        }

        for(int i=0; i<tryCount; i++) {
            for(String carName : carNames) {
                moveCar(carProgresses.get(carName));
            }

            printProgresses(carNames, carProgresses);
        }

        return findWinners(carProgresses);
    }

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

    private void printProgresses(List<String> carNames, Map<String, List<String>> carProgresses) {

        System.out.println("실행 결과");

        for (String carName : carNames) {
            List<String> progress = carProgresses.get(carName);
            String printFormat = String.join("", progress);

            System.out.println(carName + " : " + printFormat);
        }
    }

    public void moveCar(List<String> eachCarProgress) {

        int randomNumber = Randoms.pickNumberInRange(0, 9);

        if(randomNumber >= 4) {
            eachCarProgress.add("-");
        }
    }
}
