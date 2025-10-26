package racingcar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class Output {
    public static List<String> getWinner(Map<String, Integer> carMap) {
        Integer maxValue = Collections.max(carMap.values());
        List<String> finalWinner = new ArrayList<>();

        for (Map.Entry<String, Integer> data : carMap.entrySet()) {
            if (data.getValue().equals(maxValue)) {
                finalWinner.add(data.getKey());
            }
        }

        return finalWinner;
    }

    public static void finalResult(Map<String, Integer> carMap) {
        List<String> finalWinner = getWinner(carMap);
        var result = String.join(", ", finalWinner);
        System.out.println("최종 우승자 : " + result);
    }
}