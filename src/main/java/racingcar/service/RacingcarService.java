package racingcar.service;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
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

        racingcarController.printWinner(getWinnerList(nameList, currentStates));
    }

    private void tryAdvance(int[] currentStates) {
        for (int i = 0; i < currentStates.length; i++) {
            if (Randoms.pickNumberInRange(0, 9) >= 4) {
                currentStates[i] += 1;
            }
        }
    }

    private List<String> getWinnerList(String[] nameList, int[] currentStates) {
        int maxCount = Arrays.stream(currentStates).max().getAsInt();
        List<String> winnerList = new ArrayList<>();

        for (int i = 0; i < nameList.length; i++) {
            if (currentStates[i] == maxCount) {
                winnerList.add(nameList[i]);
            }
        }
        return winnerList;
    }

}
