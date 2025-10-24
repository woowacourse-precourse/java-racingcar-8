package racingcar.view;

import java.util.List;

public class OutputView {
    public void print(List<String> list){
        StringBuilder sb = new StringBuilder();
        sb.append("최종 우승자 : ");

        for(int i = 0; i < list.size() - 1; i++) {
            sb.append(list.get(i) + ", ");
        }
        sb.append(list.getLast());
        System.out.print(sb);
    }
}
