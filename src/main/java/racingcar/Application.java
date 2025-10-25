package racingcar;

import camp.nextstep.edu.missionutils.Console;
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
        String[] carNames = nameInput.split(","); //trim 하나?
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
        Set<String> carNameSet = new HashSet<>();
        Set<String> duplicateNameSet = new HashSet<>();
        //각각의 이름에 대한 예외 처리
        for(String carName : carNames) {
            String trimCarName = carName.trim();

            if(trimCarName.isEmpty()) {
                throw new IllegalArgumentException("이름을 입력하지 않은 곳이 있습니다.");
            }
            if(trimCarName.length() > 5) {
                throw new IllegalArgumentException("이름은 5자 이하여야 합니다.");
            }
            if(trimCarName.contains(" ")){
                throw new IllegalArgumentException("이름에 공백이 포함되면 안됩니다.");
            }

            if(!trimCarName.matches("^[a-z]+$")) { //*보다 + 쓰는 게 나음
                throw new IllegalArgumentException("이름은 영어 소문자만 가능합니다.");
            }
            carNameSet.add(trimCarName);
            if(!carNameSet.add(trimCarName)){
                duplicateNameSet.add(trimCarName);

            }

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



    }
}
