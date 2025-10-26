package racingcar;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void main(String[] args) {
        Race race = new Race();

        System.out.println("Input names of cars.(Divided by ,)");
        String names = readLine();
        System.out.println("Input number of repetitions");
        String repeatCount = readLine();
        race.start(names, repeatCount);
    }
}
