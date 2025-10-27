package racingcar.model;

import camp.nextstep.edu.missionutils.Randoms;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.ArrayList;

public class Racingcar {
    private Map<String, String> distanceEachCar;
    private List<String> nameList;

    /**
     * 생성자를 통해 인풋값을 활용해 초기화되는 방식 (유효성 검증 필수)
     * @param input String
     */
    public Racingcar(String input) {
        this.distanceEachCar = new HashMap<>();
        StringTokenizer st = new StringTokenizer(input, ",");
        while(st.hasMoreTokens()) {
            String name = st.nextToken();
            if (name.length() > 5) {
                throw new IllegalArgumentException("자동차 이름은 다섯 글자 이하이여야 합니다. 입력 값 : " + name);
            } else {
                this.distanceEachCar.put(name, "");
            }
        }

        // set은 순서가 관리가 안된다는 점을 유의해서 list로 관리함
        this.nameList = new ArrayList<>(this.distanceEachCar.keySet());
    }

    /**
     * 자동차 경주 기능 호출
     * @param sb StringBuilder
     * @param count int
     * @return 자동차 경주 결과 StringBuilder
     */
    public StringBuilder racingProcess(StringBuilder sb, int count) {
        for (int i = 0; i < count; i++) {
            sb = racingCycle(sb);
        }
        return getWinner(sb, count);
    }

    /**
     * 자동차 별로 랜덤 기능 반영
     * @param sb StringBuilder
     * @return 자동차 랜덤 기능 결과 StringBuilder 추가
     */
    private StringBuilder racingCycle(StringBuilder sb) {
        nameList.forEach((name) -> {
            if (Randoms.pickNumberInRange(0, 9) >= 4) {
                distanceEachCar.put(name, distanceEachCar.get(name) + "-");
            }
            sb.append(name)
                .append(" : ")
                .append(distanceEachCar.get(name))
                .append("\n");
        });
        return sb.append("\n");
    }

    /**
     * 최종 우승자 추가 (가장 많은 이동거리는 주어진 횟수보다 같거나 작은 점을 이용)
     * @param sb StringBuilder
     * @param count Integer
     * @return 최종 결과 값 반영된 StringBuilder
     */
    private StringBuilder getWinner(StringBuilder sb, int count) {
        sb.append("최종 우승자 : ");
        while(count > 0) {
            // 반복 횟수부터 -1씩 해나가며 최종 우승자를 찾기
            String winner = searchWinner(count);
            if (!winner.isEmpty()) {
                return sb.append(winner);
            } else {
                count--;
            }
        }
        // 만약 우승자가 아무도 없을 시에는 최종 우승자를 비운 상태로 반환
        return sb;
    }

    /**
     * 요구한 수치만큼 우승한 자동차 찾기
     * @param count Integer
     * @return 최종 우승자 문자열
     */
    private String searchWinner(int count) {
        List<String> winner = new ArrayList<>();
        nameList.forEach((name) -> {
            int distance = distanceEachCar.get(name).length();
            if (distance == count) {
                winner.add(name);
            }
        });
        return String.join(",", winner);
    }
}
