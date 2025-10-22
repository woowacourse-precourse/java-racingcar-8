package racingcar;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class racingGame {
    public static void start(List<String> carNameList, int iter){

        int cnt = 0;
        List<String> progress = new ArrayList<>();

        for (int i = 0; i < carNameList.size(); i++) {
            progress.add("");
        }

        System.out.println("실행결과");

        while(cnt<iter){
            for(int i=0; i<carNameList.size(); i++){

                String carName = carNameList.get(i);

                Random random = new Random();
                int randNum = random.nextInt(10);
                boolean flag = (randNum >= 4);

                if(flag){
                    progress.set(i,progress.get(i)+"-");
                }
                System.out.println(carName + " : " + progress.get(i));

            }
            System.out.println("\n");
            cnt++;
        }
    }
}
