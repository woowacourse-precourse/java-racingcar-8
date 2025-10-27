package racingcar;


import camp.nextstep.edu.missionutils.Randoms;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {
    public static void findAndPrintWinner(String[] car, Map<String, Integer> map) {
        StringBuilder sb = new StringBuilder();

        // 전진 최댓 값 추출
        int max = Collections.max(map.entrySet(), Map.Entry.comparingByValue()).getValue();

        // 공동 우승자 찾기
        for (String c : car) {
            if (max != map.get(c)) {
                map.remove(c);
            }
        }

        sb.append("최종 우승자 : ");
        sb.append(String.join(", ", map.keySet()));

        System.out.println(sb);
    }

    public static void Forward(String[] car, Map<String, Integer> map) {
        for (String c : car) {
            if (Randoms.pickNumberInRange(0, 9) >= 4) {
                map.put(c, map.get(c) + 1);
            }
            System.out.println(c + " : " + ("-").repeat(map.get(c)));
        }
    }

    public static void initMap(String[] car, Map<String, Integer> map) {
        for (String s : car) {
            if (s.length() > 5) {
                throw new IllegalArgumentException();
            }
            map.put(s, 0);
        }
    }

    public static void main(String[] args) {
        // TODO: 프로그램 구현

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼포(,) 기준으로 구분)");
        String input = readLine();


        System.out.println("시도할 횟수는 몇 회인가요?");
        int t = Integer.parseInt(readLine());

        // 자동차 이름 추출
        String[] car = input.split(",");

        Map<String, Integer> map = new HashMap<>();

        // map init
        initMap(car, map);

        // 전진
        System.out.println("실행 결과");
        for (int i = 0; i < t; i++) {
            Forward(car, map);
            System.out.println();
        }

        findAndPrintWinner(car, map);


    }
}
