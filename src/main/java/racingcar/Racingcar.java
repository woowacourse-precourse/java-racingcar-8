package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;

import java.util.*;

public class Racingcar {

    public void run() {

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();
        String carNames[] = parseAndValidateCarNames(input);

        System.out.println("시도할 횟수는 몇 회인가요?");
        String val = Console.readLine();
        int tryCount = validateCount(val);

        Map<String, String> map = new HashMap<>();

        for(String name : carNames){
            map.put(name, "");
        }

        for(int i=0; i<tryCount; i++){
            racing(carNames, map);
            printRacing(map);
        }

        printResult(map);

    }

    private void printResult(Map<String, String> map) {
        List<String> winners = new ArrayList<>();

        int maxDistance = findMaxDistance(map);
        addWinder(winners, map, maxDistance);

        System.out.println("최종 우승자 : " + String.join(", ", winners));
    }

    private void addWinder(List<String> winners, Map<String, String> map, int maxDistance) {
        for(String key: map.keySet() ){
            addIfWinder(winners, key, map, maxDistance);
        }
    }

    private void addIfWinder(List<String> winners, String name, Map<String, String> map, int maxDistance) {
        if(map.get(name).length() == maxDistance){
            winners.add(name);
        }
    }

    private int findMaxDistance(Map<String, String> map) {
        int max = 0;
        for(String key : map.keySet()){
            max = Math.max(max, map.get(key).length());
        }

        return max;
    }

    private void printRacing(Map<String, String> map) {
        System.out.println("실행 결과");

        for(String key : map.keySet()){
            System.out.printf("%s : %s\n", key, map.get(key));
        }
        System.out.println();
    }

    private void racing(String[] carNames, Map<String, String> map) {

        for(String name : carNames){
            int rand = Randoms.pickNumberInRange(0, 9);
            boolean b = validateMoveForward(rand);
            moveCar(name, b, map);

        }
    }

    private void moveCar(String name, boolean b, Map<String, String> map) {
        if(b){
            moveForward(name, map);
        }
    }

    private void moveForward(String name, Map<String, String> map) {
        map.put(name, map.getOrDefault(name, "")+"-");
    }

    private boolean validateMoveForward(int rand) {
        return rand >= 4;
    }

    private int validateCount(String val) {
        int count = parseCount(val);
        validateCountIsPositive(count);
        return count;
    }

    private void validateCountIsPositive(int count) {
        if (count < 0) {
            throw new IllegalArgumentException();
        }
    }

    private int parseCount(String val) {
        try{
            return Integer.parseInt(val);
        } catch (NumberFormatException e){
            throw new IllegalArgumentException();
        }
    }

    private String[] parseAndValidateCarNames(String input) {
        String[] carNames = Arrays.stream(input.split(","))
                .map(String::trim)
                .toArray(String[]::new);

        for(String name : carNames) {
            validateCarName(name);
        }

        return carNames;
    }

    private void validateCarName(String name) {
        if(name.isEmpty()) {
            throw new IllegalArgumentException();
        }
        if(name.length() > 5) {
            throw new IllegalArgumentException();
        }
    }
}
