package racingcar.view;

import java.util.List;

public class OutputView {
    // 과정 출력
    public void printRacing(List<String> racinginfo) {
        for (int i = 0; i < racinginfo.size(); i++) { System.out.println(racinginfo.get(i)); }
        System.out.println(); // 라운드 구분
    }
    // 결과 출력
    public void printWinner(String winner) { System.out.println("최종 우승자 : " + winner); }
}
