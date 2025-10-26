package racingcar.view;

import racingcar.repository.RacingInfo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class RacingResult {

    public static void printRacingMiddleResult(RacingInfo info){
        Map<String, Integer> car = info.getCarsNameMap();
        for (String carName : car.keySet()){
            int advancesNumber = car.get(carName);
            System.out.println(carName + " : " + forwardDash(advancesNumber));
        }
    }

    private static String forwardDash(int num){
        String dash = "-";
        return dash.repeat(num);
    }

    public void printRacingFinalResult(RacingInfo info){
        String result = String.join(". ", RacingFinalResult(info));
        System.out.println("최종 우승자 : " + result);
    }

    private List<String> RacingFinalResult(RacingInfo info){
        Map<String, Integer> car = info.getCarsNameMap();
        Integer max = Collections.max(car.values());
        List<String> maxKeys = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : car.entrySet()){
            if (entry.getValue().equals(max)){
                maxKeys.add(entry.getKey());
            }
        }
        return maxKeys;
    }


}
