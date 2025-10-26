package racingcar;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;
import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;



public class Application {
    public static void runSingleRound(HashMap<String, Integer> mp) {
        mp.forEach((key, value) -> {
            if (Randoms.pickNumberInRange(0, 9) >= 4) {
                mp.put(key, value + 1);
            }
        });
    }

    public static void printSingleRound(HashMap<String, Integer> mp) {
        mp.forEach((key, value) -> {
            System.out.printf("%s : ", key);
            for(int j = 0; j < value; j++){
                System.out.print("-");
            }
            System.out.print("\n");
        });
    }

    public static void printCampions(HashMap<String, Integer> mp, Queue<String> q) {
        int tmp = 0;
        for (HashMap.Entry<String, Integer> entry : mp.entrySet()) {
            String key = entry.getKey();
            int value = entry.getValue();

            if (value > tmp) {
                tmp = value;
                q.clear();
                q.add(key);
            } else if (value == tmp) {
                q.add(key);
            }
        }
    }

    public static void main(String[] args) {
        // TODO: 프로그램 구현


        HashMap<String, Integer> mp = new HashMap<>();
        Queue<String> q = new LinkedList<>();

        String str;
        int cnt;

        //1. 입력
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        str = Console.readLine();
        if(str.contains(" ")){
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }
        System.out.println("시도할 횟수는 몇 회인가요?");
        cnt = Integer.parseInt(Console.readLine());



        String[] peoples = str.split(","); // , 를 기준으로 제거

        //2. 이름 길이 검증
        for (String people : peoples) {
            if (people.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다.");
            }
        }

        //3. 경기 진행
        for (String people : peoples) {
            mp.put(people, 0);
        }

        for(int i=0; i < cnt;i++) {
            //차수 별 진행 상황
            runSingleRound(mp);
            //차수 별 실행 결과 출력
            printSingleRound(mp);
            System.out.print("\n");
        }

        //4. 최종 우승자 확인, 람도 표현식 내부에서는 외부의 지역 변수를 수정할 수 없다!(완료)
        printCampions(mp, q);
        String result = String.join(", ", q);
        System.out.printf("최종 우승자 : %s", result);
    }
}
