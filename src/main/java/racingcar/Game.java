package racingcar;

import camp.nextstep.edu.missionutils.Randoms;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/**
 * 실제 게임을 진행시키는 역할입니다.
 */
public class Game {
    private ArrayList<String> winners;
    private ArrayList<Car> entry;
    private int attempts;
    private final int condition = 4;

    // constructor
    // trial = 시도 횟수
    public Game(ArrayList<Car> names, int trial) {
        winners = new ArrayList<>();
        entry = names;
        attempts = trial;
    }


    /**
     * 이번 게임의 우승자들을 String ArrayList로 반환합니다.
     *
     * @return 게임의 우승자들의 이름의 String ArrayList
     */
    public ArrayList<String> getWinners() {
        return winners;
    }

    /**
     * 이번 게임에 참가한 자동차들의 Car object를 ArrayList로 반환합니다.
     *
     * @return 참가자들의 Car object ArrayList
     */
    public ArrayList<Car> getEntry() {
        return entry;
    }

    /**
     * 이번 게임에서 진행을 시도한 횟수를 정수로 반환합니다.
     *
     * @return 진행을 시도한 횟수의 정수 값
     */
    public int getAttempts() {
        return attempts;
    }

    // Actual game play

    /**
     * 하나의 게임을 내부에 저장된 참가자들과 시도 횟수를 바탕으로 진행합니다. 차수마다 random 값을 굴려 현재 Car가 전진했다면 Car 내부의 history에 true를 추가하고 전진 횟수를 업데이트
     * 합니다. 전진하지 못했다면 history에 false를 추가하지만 전진 횟수는 업데이트 하지 않습니다. 게임이 끝나면 제일 많이 전진한 자동차를 찾습니다.
     */
    public void play() {
        for (int i = 0; i < attempts; i++) {
            for (Car car : entry) {
                ArrayList<Boolean> prevHistory = car.getHistory();
                boolean isProceed = random() >= condition;
                prevHistory.add(isProceed); // add boolean to history whether it proceeded or not
                if (isProceed) {
                    car.setNumOfProceed(car.getNumOfProceed() + 1); // 진행했을 경우 진행도 업데이트
                }
                car.setHistory(prevHistory); // update the history
            }
        }

        findWinner(); // find the final winners and store to winners

    }

    /**
     * 진행한 게임을 바탕으로 제일 많이 전진한 우승자를 찾습니다. 이 메소드는 play() 내부에서만 쓰여야합니다.
     */
    private void findWinner() {

        Car max = Collections.max(entry, (c1, c2) ->
                (c1.getNumOfProceed() > c2.getNumOfProceed()) ? 1 : -1);

        for (Car car : entry) {
            if (car.getNumOfProceed() >= max.getNumOfProceed()) { // update winners here
                winners.add(car.getName());
            }
        }
    }

    private int random() {
        return Randoms.pickNumberInRange(0, 9);
    }
}

