package racingcar;
import camp.nextstep.edu.missionutils.Console;

public class Input {

    public static String[] readCars(){

        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input = Console.readLine();

        return input.split(",");
    }

    public static int readTry(){
        System.out.println("시도할 횟수는 몇 회인가요?");
        String input = Console.readLine();

        int count = parseTry(input);

        validationTry(count);

        return count;
    }

    private static int parseTry(String input){
        try{
            return Integer.parseInt(input);
        }catch(NumberFormatException e){
            throw new IllegalArgumentException("올바른 숫자를 입력해주세요!");
        }
    }

    private static void validationTry(int count){

        if(count <= 0) throw new IllegalArgumentException("올바른 숫자를 입력해주세요!");
    }
}
