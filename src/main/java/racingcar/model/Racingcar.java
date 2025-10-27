package racingcar.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.ArrayList;

public class Racingcar {
    private Map<String, Integer> distanceEachCar;
    private List<String> nameList;

    /**
     * 생성자를 통해 인풋값을 활용해 초기화되는 방식 (유효성 검증 필수)
     * @param input String
     */
    public Racingcar(String input) {
        this.distanceEachCar = new HashMap<>();
        StringTokenizer st = new StringTokenizer(input, ",");
        while(st.hasMoreTokens()) {
            this.distanceEachCar.put(st.nextToken(), 0);
        }

        // set은 순서가 관리가 안된다는 점을 유의해서 list로 관리함
        this.nameList = new ArrayList<>(this.distanceEachCar.keySet());
    }

    /**
     * 자동차 경주 기능 호출
     * @param sb StringBuilder
     * @param count int
     * @return sb StringBuilder (주행 결과)
     */
    public StringBuilder racingProcess(StringBuilder sb, int count) {
        this.nameList.forEach((i) -> sb.append(i).append(" : ").append("\n"));
        // 카운트 별 반복 필요 주행 기능 필요
        return sb;
    }

    // 최종결과 발표 기능 필요
    public StringBuilder getWinner(StringBuilder sb) {

        return sb;
    }
}
