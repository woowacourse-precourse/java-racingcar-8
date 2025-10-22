package racingcar;

import java.util.ArrayList;
import java.util.HashMap;

public class GameOutput {

    private static final char PRINT_SIGN= '-';
    private static void printHistorySetter(ArrayList<String> members, HashMap<String, String> printHistory) {
        for (String car : members) { // 더 좋은방법이 있나?
            printHistory.put(car, "");
        }
    }

    private static void printGameHelper(HashMap<String, String> printHistory, String name, boolean isProceed) {
        if(isProceed){
            String prev = printHistory.get(name);
            StringBuilder bf = new StringBuilder(prev);
            printHistory.put(name,bf.append(PRINT_SIGN).toString());
        }

        System.out.println(name+" : "+printHistory.get(name));
    }

    public static void printGame(ArrayList<String> members,
                                 HashMap<String, ArrayList<Boolean>> history) {

        // assume that all members have the same arraylist length
        int attempts = history.get(members.getFirst()).size();

        HashMap<String, String> printHistory = new HashMap<>();
        printHistorySetter(members, printHistory);

        for (int i = 0; i < attempts; i++) {
            for (String car : members) {
                printGameHelper(printHistory, car, history.get(car).get(i));
            }
            System.out.println();
        }


    }

    public static void printWinner(ArrayList<String> winners) {
        System.out.println("최종 우승자: " + String.join(",", winners));
    }

    public static void printResult(ArrayList<String> members, HashMap<String, ArrayList<Boolean>> history,
                                   ArrayList<String> winners) {
        System.out.println("실행 결과");
        printGame(members, history);
        printWinner(winners);
    }
}
