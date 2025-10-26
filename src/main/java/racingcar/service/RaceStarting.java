package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.repository.RacingInfo;

import java.util.Map;

public class RaceStarting {
    static RacingInfo info = new RacingInfo();

    public static void Race(){
        Map<String, Integer> car = info.getCarsNameMap();
        int RaceTimes = info.getTimes();
        System.out.println("실행 결과");
        for (int i = 0; i < RaceTimes; i++) {
            Racing(car);
        }

    }

    private static void Racing(Map<String, Integer> car) {
        for(String carName : car.keySet()){
            int num = Randoms.pickNumberInRange(0, 9);
            RaceDecision(num, carName);
        }
    }

    private static void RaceDecision(int num, String carName) {
        if(num >= 4){
            info.increasePosition(carName);
        }
    }
}
