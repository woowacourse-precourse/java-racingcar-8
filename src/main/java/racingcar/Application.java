package racingcar;

import camp.nextstep.edu.missionutils.Console;
import camp.nextstep.edu.missionutils.Randoms;
import java.net.SocketOption;
import java.util.List;
import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Application app = new Application();

        String[] names = app.inputName();
        int number = app.inputNumber();

        List<String> race = app.start(names);
        List<String> results = app.racing(race, number);
        app.winner(results);
    }


    public String[] inputName() {
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String name = Console.readLine();

        String[] names=name.split(",");
        for(String n: names){
            validateCarName(n);
        }
        return names;
    }

    public int inputNumber() {
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input=Console.readLine();
        return validateTryNumber(input);
    }

    public List<String> start(String[] name) {
        System.out.println("\n실행 결과");
        List<String> start = new ArrayList<>();
        for (String s : name) {
            start.add(s + " : ");
        }
        return start;
    }

    //모든 차 1회 전진시도,
    public List<String> tryOnce(List<String> race) {
        for (int i = 0; i < race.size(); i++) {
            if (Randoms.pickNumberInRange(0, 9) >= 4) {
                race.set(i, race.get(i)+"-");
            }
        }
        return race;
    }

    //입력받은 숫자만큼 전진시도 수행
    public List<String> racing (List<String> cars, int number) {
        for (int i = 0; i < number; i++) {
            cars = tryOnce(cars);
            printRoundResult(cars);
        }
        return cars;
    }

    //전진시도 결과 출력
    public String printRoundResult(List<String> race) {
        StringBuilder sb = new StringBuilder();
        for (String s:race) {
            sb.append(s).append("\n");
        }
        String result=sb.toString();
        System.out.println(result);
        return result;
    }

    public void winner(List<String> cars) {
        int maxLength= maxLength(cars);
        StringBuilder winners = new StringBuilder();

        for (String s : cars) {
            String name=isWinner(maxLength,s);
            if (isshared(winners,s,maxLength)) {
                winners.append(", ");
            }
            winners.append(name);
        }
        System.out.println("최종 우승자 : " + winners.toString());
    }

    public String isWinner(int maxLength, String A){
        int distance = distance(A);
        String[] parts=A.split(":");
        String winner="";
        if (maxLength == distance) {
            winner=parts[0].trim();
        }
        return winner;
    }

    //공동우승자 확인
    public boolean isshared (StringBuilder s,String a,int maxLength){
        return (maxLength == distance(a) && s.length()>0);
    }

    public int distance (String s){
        String[] parts=s.split(":");
        String distance=parts[1];
        return distance.length();
    }

    public int maxLength(List<String> A){
        int maxLength=0;
        for (String s : A) {
            int distance = distance(s);
            if (distance > maxLength) {
                maxLength = distance;
            }
        }return maxLength;
    }

    public void validateCarName(String name){
        name = name.trim();
        if(name.isEmpty()){
            throw new IllegalArgumentException("자동차 이름은 비어있을 수 없습니다.");
        }
        if(name.length()>5){
            throw new IllegalArgumentException("자동차 이름은 5글자를 초과할 수 없습니다.");
        }
    }

    public int validateTryNumber(String input){
        try{
            int number = Integer.parseInt(input);
            if(number<=0){
                throw new IllegalArgumentException("시도 횟수는 1 이상이어야 합니다.");
            }
            return number;
        }catch(NumberFormatException e){
            throw new IllegalArgumentException("시도 횟수는 숫자만 입력 가능합니다.");
        }
    }
}
