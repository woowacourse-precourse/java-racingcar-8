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
