package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.HashMap;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        // 자동차 이름 입력

        //경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String nameInput = Console.readLine();
        if (nameInput == null || nameInput.trim().isEmpty()) {
            throw new IllegalArgumentException("이름을 입력해주세요."); // 입력 자체가 비었을 때
        }
        String[] carNames = nameInput.split(",",-1);// ""도 포함시키기!
        //입력 예외 처리
        //입력 전체에 대한 예외 처리
        if(carNames.length >10) {
            throw new IllegalArgumentException("이름은 10개까지만 입력 가능합니다.");
        }
        if(carNames.length==1) {
            throw new IllegalArgumentException("자동차 이름을 두 개 이상 입력해야 합니다.");
        }
        //이름 중복되면 안됨->HashSet
        // pobi, tom, mat, pobi
        Map<String, Integer> carNameMap = new HashMap<>();
        Set<String> duplicateNameSet = new HashSet<>();
        //각각의 이름에 대한 예외 처리
        for(String carName : carNames) {
            carName = carName.trim();

            if(carName.isEmpty()) {
                throw new IllegalArgumentException("이름을 입력하지 않은 곳이 있습니다.");
            }
            if(carName.length() > 5) {
                throw new IllegalArgumentException("이름은 5자 이하여야 합니다.");
            }
            if(carName.contains(" ")){
                throw new IllegalArgumentException("이름에 공백이 포함되면 안됩니다.");
            }

            if(!carName.matches("^[a-z]+$")) { //*보다 + 쓰는 게 나음
                throw new IllegalArgumentException("이름은 영어 소문자만 가능합니다.");
            }

            if(carNameMap.containsKey(carName)){
                duplicateNameSet.add(carName);
            }
            carNameMap.put(carName,0);
        }
        if(!duplicateNameSet.isEmpty()) {
            throw new IllegalArgumentException("중복된 이름이 있습니다: "+duplicateNameSet);
        }

        /// ////////////////////
        //시도할 횟수 입력받기
        System.out.println("시도할 횟수는 몇 회인가요?");
        long tryInput =Long.parseLong(Console.readLine());
        if(tryInput < 1) {
            throw new IllegalArgumentException("시도할 횟수를 입력하세요(1 이상)");
        }
        /// //////////////////
        //실행
        //map은 인덱스x->for-each문 사용
        System.out.println("실행 결과");
        for(int i =0;i<tryInput;i++) {
            for(String carName : carNameMap.keySet()) {
                if(Randoms.pickNumberInRange(0,9)>=4){
                    carNameMap.replace(carName, carNameMap.get(carName)+1);
                }
                System.out.println(carName+" : "+"-".repeat(carNameMap.get(carName)));
            }
            System.out.println();
        }
        System.out.println();
        /// ////////////////////////////
        //우승자 출력(carNameMap.get(carName)이 가장 큰 수)
        Set<String> winnerNameSet = new HashSet<>();
        Set<Integer> moveNumSet = new HashSet<>(); //중복 제거용
        int max = Integer.MIN_VALUE;
        for(String carName : carNameMap.keySet()) {
            moveNumSet.add(carNameMap.get(carName));
        }
        for(int moveNum : moveNumSet) {
            if(max<moveNum) {
                max = moveNum;
            }

        }
        for(String carName : carNameMap.keySet()) {
            if(carNameMap.get(carName)==max) {
                winnerNameSet.add(carName);
            }
        }

        System.out.println("최종 우승자 : "+String.join(", ",winnerNameSet)); //우승자 출력(단독.공동)

    }
}
