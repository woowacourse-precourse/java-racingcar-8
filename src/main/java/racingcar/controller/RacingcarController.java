package racingcar.controller;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class RacingcarController {

    public String[] getNameList() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String names = Console.readLine();
        String[] nameList = names.split(",");
        if (nameList.length == 0) {
            throw new IllegalArgumentException();
        }

        for (String name : nameList) {
            if (name.isEmpty() || name.length() > 5) {
                throw new IllegalArgumentException();
            }
        }
        return nameList;
    }

    public int getTryCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String tryCount = Console.readLine();
        try {
            return Integer.parseInt(tryCount);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    public void printCurrentStates(String[] nameList, int[] currentStates) {
        for (int i = 0; i < nameList.length; i++) {
            System.out.println(nameList[i] + " : " + "-".repeat(currentStates[i]));
        }
        System.out.println();
    }

    public void printWinner(List<String> winnerList) {
        System.out.println("최종 우승자 : " + String.join(", ", winnerList));
    }

}
