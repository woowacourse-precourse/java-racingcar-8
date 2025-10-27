package racingcar;

import java.util.ArrayList;
import java.util.Random;

public class Application {

    public static String[] list;
    public static int cnt;
    public static ArrayList<String> result = new ArrayList<String>();

    public static void opening(){
        
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input_1 = camp.nextstep.edu.missionutils.Console.readLine();
        list = input_1.split(",");
        check_carname();

        System.out.println("시도할 횟수는 몇 회인가요?");
        String input_2 = camp.nextstep.edu.missionutils.Console.readLine();
        cnt  = Integer.parseInt(input_2);

    }

    public static void check_carname(){
        for(int i = 0; i<list.length;i++){
            int name_length = list[i].length();
            if(name_length>5){
                throw new IllegalArgumentException();
            }
            if(name_length==0){
                throw new IllegalArgumentException();
            }
        }
    }

    public static void ending(){
        for(int i = 0; i< result.size();i++){
            System.out.println(result.get(i));
        }
    }


    public static void play(){
        //play and print
        play_setting(); 
        for(int i =0; i<cnt;i++){
            play_step();
        }     
        play_result();
    }
    public static void play_setting(){
        // TODO : set car
    }
    public static void play_step(){
        // TODO : play step for all car
    }
    public static void play_result(){
        // TODO : check all car & make result
    }
    

    public static boolean picked_random(){
        int numb =camp.nextstep.edu.missionutils.Randoms.pickNumberInRange(0,9);
        if( numb>=4){
            return true;
        }else{
            return false;
        }
    }
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        opening();
        play();
        ending();
    }
}
