package racingcar.view;

import java.util.List;

public class OutputView {

    public static void printInstruction(){
        newLine();
        System.out.println("실행 결과");
    }

    public static void newLine(){
        System.out.println();
    }

    public static void printRunResult(String name, int number){
        System.out.print(name + " : ");
        for(int i=0; i<number; i++){
            System.out.print("-");
        }
        System.out.println();
    }

    public static void printWinner(List<String> result){
        String output = String.join(", ", result);
        System.out.println("최종 우승자 : " + output);
    }
}
