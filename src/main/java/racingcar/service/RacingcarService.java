package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import racingcar.controller.RacingcarController;

public class RacingcarService {

    private final RacingcarController racingcarController = new RacingcarController();

    public void startRace() {
        String[] nameList = racingcarController.getNameList();
        int tryCount = racingcarController.getTryCount();
        race(nameList, tryCount);
    }

    private void race(String[] nameList, int tryCount) {
        int[] currentStates = new int[nameList.length];

        for (int i = 0; i < tryCount; i++) {
            tryAdvance(currentStates);
            racingcarController.printCurrentStates(nameList, currentStates);
        }
    }

    private void tryAdvance(int[] currentStates) {
        for (int i = 0; i < currentStates.length; i++) {
            if (Randoms.pickNumberInRange(0, 9) >= 4) {
                currentStates[i] += 1;
            }
        }
    }

}
