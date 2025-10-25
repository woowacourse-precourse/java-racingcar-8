package racingcar.view;

import racingcar.util.PrintUtil;

public class ConsoleOutput {


    public void printCarDistance(String name, int distance) {
        System.out.println(PrintUtil.makeCarDistance(name, distance));
    }
}
