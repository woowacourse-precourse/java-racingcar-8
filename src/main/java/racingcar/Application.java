package racingcar;

import java.util.ArrayList;

public class Application {

    public static String[] list;
    public static int[] car_step;
    public static int cnt;
    public static ArrayList<String> result = new ArrayList<String>();

    public static void opening(){
        
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String input_1 = camp.nextstep.edu.missionutils.Console.readLine();
        list = input_1.split(",");
        check_carname();

        System.out.println("시도할 횟수는 몇 회인가요?");
        String input_2 = camp.nextstep.edu.missionutils.Console.readLine();
        if(input_2 == null || input_2.equals("")){
            throw new IllegalArgumentException();
        }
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
        System.out.print("최종 우승자 :");
        for(int i = 0; i< result.size();i++){
            System.out.println(" " + result.get(i));
            if(i != result.size()-1){
                System.out.print(",");
            }
        }
    }


    public static void play(){
        //play and print
        play_setting(); 
        for(int i =0; i<cnt;i++){
            play_step();
            play_result();
        }     
        result_list();

    }
    public static void play_setting(){
        car_step = new int[list.length];
    }
    public static void play_step(){
        for(int i = 0; i<list.length;i++){
            if(picked_random()){
                car_step[i]++;
            }
        }
    }
    public static void play_result(){
        for(int i = 0; i<list.length;i++){
            System.out.print(list[i] + " : ");
            for(int j = 0; j<car_step[i];j++){
                System.out.print("-");
            }
            System.out.println();
        }
        System.out.println();
    }
    public static void result_list(){
        int max = 0;
        for(int i = 0; i<list.length;i++){
            if(max<car_step[i]){
                max = car_step[i];
            }
        }
        for(int i = 0; i<list.length;i++){
            if(max == car_step[i]){
                result.add(list[i]);
            }
        }  
        // System.out.println(list.length);
        // System.out.println(list);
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
