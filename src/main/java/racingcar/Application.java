package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import racingcar.repository.CarRepository;
import racingcar.service.CarService;
import racingcar.util.Validator;
import racingcar.view.PrintProxy;
import racingcar.view.PrintTarget;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Application {

    public static void main(String[] args) {


        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        System.out.println("시도할 횟수는 몇 회인가요?");
        int attemptCount = Integer.parseInt(Console.readLine());

        String[] split = input.split(",");

        CarService carService = new CarService(new CarRepository(), new Validator());
        carService.racing(input, attemptCount);

        Map<String, Integer> map = new HashMap<>();

        for (int i = 0; i < split.length; i++) {
            map.put(split[i], 0);
        }


        System.out.println("실행 결과");
        for (int i = 0; i < attemptCount; i++) {

            for (String car : map.keySet()) {

                int random = Randoms.pickNumberInRange(0, 9);

                if (random < 4) continue; // 4이하면 작업수행 X

                map.put(car, map.getOrDefault(car, 0) + 1);

            }
            PrintProxy printProxy = new PrintProxy(new PrintTarget());
            printProxy.printResult(map);
        }


        int maxValue = map.values().stream()
                .mapToInt(i -> i)
                .max()
                .getAsInt();

        StringBuilder sb = new StringBuilder();

        List<String> list = map.entrySet()
                .stream()
                .filter(i -> i.getValue() == maxValue)
                .map(i -> i.getKey())
                .toList();


        String result = String.join(",", list);
        System.out.println("최종 우승자 : " + result);

    }
}
