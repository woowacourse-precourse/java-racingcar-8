package racingcar.view;

import static racingcar.view.Message.REQUEST_CAR_NAMES;
import static racingcar.view.Message.REQUEST_ROUND_COUNT;
import static racingcar.view.Message.RESPONSE_ROUND_RESULT;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class InputView {
    private static void printMessage(Message message) {
        System.out.println(message.getMessage());
    }

    public static String requestCarNames() {
        printMessage(REQUEST_CAR_NAMES);
        return Console.readLine();
    }

    public static String requestRoundCount() {
        printMessage(REQUEST_ROUND_COUNT);
        String requestRoundCount = Console.readLine();
        printWhiteLine();
        return requestRoundCount;
    }

    public static void responseMessage() {
        printMessage(RESPONSE_ROUND_RESULT);
    }

    public static void printWhiteLine(){
        System.out.println();
    }

    public static <T> void printList(List<T> list){
        list.forEach(System.out::println);
        printWhiteLine();
    }
}
