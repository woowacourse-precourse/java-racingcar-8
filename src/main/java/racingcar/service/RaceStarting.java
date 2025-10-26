package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.repository.RacingInfo;

import java.util.Map;
/**
 * 자동차 경주를 시작하는 서비스 클래스.
 */
public class RaceStarting {
    private static final RacingInfo info = new RacingInfo();
    /**
     * 레이스를 실행.
     * 저장된 자동차 목록과 시도 횟수를 기반으로 결과를 출력.
     */
    public static void race(){
        Map<String, Integer> car = info.getCarsNameMap();
        int RaceTimes = info.getTimes();
        System.out.println("실행 결과");
        for (int i = 0; i < RaceTimes; i++) {
            racing(car);
        }
    }

    private static void racing(Map<String, Integer> car) {
        for (String carName : car.keySet()){
            int num = Randoms.pickNumberInRange(0, 9);
            raceDecision(num, carName);
        }
    }

    private static void raceDecision(int num, String carName) {
        if (num >= 4){
            info.increasePosition(carName);
        }
    }
}
