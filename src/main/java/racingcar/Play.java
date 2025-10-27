package racingcar;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import camp.nextstep.edu.missionutils.Randoms;

public class Play {
    private List<String> carName;
    private int attemptCount;
    private Map<String, Integer> carMap = new HashMap<String, Integer>();

    public Play(List<String> carName, int attemptCount) {
        this.carName = carName;
        this.attemptCount = attemptCount;
    }

    public void randomNum(String name) {
        int num = Randoms.pickNumberInRange(0, 9);

        if (4 <= num) {
            this.carMap.put(name, this.carMap.get(name) + 1);
        }
    }

    public void calculatePosition() {
        for (int i = 0; i < this.carName.size(); i++) {
            randomNum(this.carName.get(i));
        }
    }

    public void printResult() {
        for (Map.Entry<String, Integer> data : this.carMap.entrySet()) {
            System.out.print(data.getKey() + " : ");

            for (int k = 0; k < data.getValue(); k++) {
                System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }


    public Map<String, Integer> moveForward() {
        for (int i = 0; i < this.carName.size(); i++) {
            this.carMap.put(this.carName.get(i), 0);
        }

        System.out.println("\n실행 결과");

        for (int i = 0; i < this.attemptCount; i++) {
            calculatePosition();
            printResult();
        }

        return this.carMap;
    }
}
