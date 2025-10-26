package racingcar.view;

import racingcar.repository.RacingInfo;

import java.util.Map;

public class RacingResult {
    private static final RacingInfo info = new RacingInfo();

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


}
