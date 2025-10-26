package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.repository.RacingInfo;

import java.util.Map;

import static racingcar.view.RacingResult.printRacingMiddleResult;

/**
 * 자동차 경주를 시작하는 서비스 클래스.
 */
public class RaceStarting {
    private final RacingInfo info;

    public RaceStarting(RacingInfo info) {
        this.info = info;
    }

    /**
     * 레이스를 실행.
     * 저장된 자동차 목록과 시도 횟수를 기반으로 결과를 출력.
     */
    public void race(){
        Map<String, Integer> car = info.getCarsNameMap();
        int RaceTimes = info.getTimes();
        System.out.println("실행 결과");
        for (int i = 0; i < RaceTimes; i++) {
            racing(car);
            printRacingMiddleResult(info);
            System.out.println();
        }
    }

    private void racing(Map<String, Integer> car) {
        for (String carName : car.keySet()){
            int num = Randoms.pickNumberInRange(0, 9);
            raceDecision(num, carName);
        }
    }

    private void raceDecision(int num, String carName) {
        if (num >= 4){
            info.increasePosition(carName);
        }
    }
}
