package racingcar;

import java.util.*;

public class Output {
    private Map<String, Integer> carMap = new HashMap<String, Integer>();

    public Output(Map<String, Integer> carMap) {
        this.carMap = carMap;
    }

    public List<String> getWinner() {
        Integer maxValue = Collections.max(this.carMap.values());
        List<String> finalWinner = new ArrayList<>();

        for (Map.Entry<String, Integer> data : this.carMap.entrySet()) {
            if (data.getValue().equals(maxValue)) {
                finalWinner.add(data.getKey());
            }
        }

        return finalWinner;
    }

    public void finalResult() {
        List<String> finalWinner = getWinner();
        var result = String.join(", ", finalWinner);

        System.out.println("최종 우승자 : " + result);
    }
}