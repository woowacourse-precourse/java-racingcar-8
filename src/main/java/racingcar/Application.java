package racingcar;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Scanner scanner = new Scanner(System.in);
        System.out.println("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)");
        String name = scanner.nextLine();
        String[] names = name.split(",");
        ArrayList<String> namesList= new ArrayList<String>(Arrays.asList(names));


        try {
            namesList.forEach(nameItem -> {
                if (nameItem.length() > 5) {
                    throw new IllegalArgumentException("자동차 이름은 5자 이하만 가능합니다: " + nameItem);
                }
            });
        } catch (IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
            System.exit(1);
        }


    }
}
