package racingcar;

import java.util.ArrayList;
import java.util.List;

public class PrintResult {

    public static void printCarProgress(String carName,List<String> progress,int i){
        System.out.println(carName + " : " + progress.get(i));
    }

    //메서드화 하기 애매하지만, "출력"하는 함수는 모두 printResult에 넣기 위해 작성하였습니다.
    public static void printNewLine(){
        System.out.println();
    }


    public static void printWinnerList(List<String> carNameList, List<Integer> winnerIndexList){
        List<String> winnerList = new ArrayList<>();
        for(int i=0; i<winnerIndexList.size(); i++){
            winnerList.add(carNameList.get(winnerIndexList.get(i)));
        }
        System.out.print("최종 우승자 : ");
        for(int i=0; i<winnerList.size(); i++){
            if(i == winnerList.size()-1) {
                if(i == 0){
                    System.out.print(winnerList.get(i));
                }
                else{
                    System.out.print(" "+winnerList.get(i));
                }
            }
            else{
                if(i == 0){
                    System.out.print(winnerList.get(i)+ ",");
                }
                else {
                    System.out.print(" " + winnerList.get(i) + ",");
                }
            }
        }
    }
}
