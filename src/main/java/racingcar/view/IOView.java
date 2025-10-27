package racingcar.view;

import camp.nextstep.edu.missionutils.Console;
import racingcar.domain.Car;
import racingcar.util.Validators;

import java.util.ArrayList;
import java.util.List;
import java.util.StringJoiner;

public class IOView {

    public static List<String> readCarNames() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String line = Console.readLine();
        if (line == null) {
            throw new IllegalArgumentException("입력이 비어 있습니다.");
        }
        String[] parts = line.split(",");
        List<String> names = new ArrayList<>();
        for (String p : parts) {
            names.add(p.trim());
        }
        Validators.validateNamesList(names);
        return names;
    }

    public static int readAttemptCount() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String line = Console.readLine();
        return Validators.parsePositiveInt(line);
    }

    public static void printStart() {
        System.out.println();
        System.out.println("실행 결과");
    }

    public static void printRound(List<Car> cars) {
        for (Car c : cars) {
            System.out.println(c.getName() + " : " + "-".repeat(c.getPosition()));
        }
        System.out.println();
    }

    public static void printWinners(List<String> winners) {
        StringJoiner sj = new StringJoiner(", ");
        for (String w : winners) {
            sj.add(w);
        }
        System.out.println("최종 우승자 : " + sj);
    }
}
