package racingcar;

import camp.nextstep.edu.missionutils.Console;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.StringJoiner;
import java.util.StringTokenizer;

public class Application {
    public static void main(String[] args) {
        // (,)를 기준으로 문자열 토큰화
        StringTokenizer st = new StringTokenizer(Console.readLine(), ",");

        // 자동차 인스턴스들의 배열
        ArrayList<Car> cars = new ArrayList<>();

        while (st.hasMoreTokens()) {
            String name = st.nextToken();

            // 이름 길이 예외처리
            if (name.length() > 5) {
                throw new IllegalArgumentException("이름이 너무 깁니다.");
            }
            // 알파벳 이외의 값 예외처리
            if (!name.matches("[a-zA-Z]+")) {
                throw new IllegalArgumentException("영문자만 입력 가능합니다.");
            }

            Car car = new Car(name);
            cars.add(car);
        }

        // 시도 횟수 입력받기 / 예외처리
        int tries = Integer.parseInt(Console.readLine());
        if (tries <= 0) {
            throw new IllegalArgumentException("시도 횟수는 0보다 커야합니다.");
        }

        // 전진 메서드를 시도 횟수 만큼 실행 / 실행 결과 출력
        System.out.println("실행 결과");
        for (int i = 0; i < tries; i++) {
            StringBuilder sb = new StringBuilder();

            for (int j = 0; j < cars.size(); j++) {
                cars.get(j).tryAccelerate();
                sb.append(cars.get(j).getName()).append(" : ").append(cars.get(j).getCountString()).append("\n");
            }

            System.out.println(sb.toString());
        }

        // Car.count를 기준으로 배열을 내림차순 정렬
        cars.sort(Comparator.comparing(Car::getCount).reversed());

        // 첫 번째 인덱스 Car의 count와 같은 Car를 리스트로 저장(중복 우승자 위함)
        List<Car> victories = cars.stream()
                .filter(c -> c.getCount() == cars.getFirst().getCount())
                .toList();

        // 쉼표(,)를 구분자로 설정하여 우승자 문자열 생성
        StringJoiner result = new StringJoiner(", ");
        for (Car car : victories) {
            result.add(car.getName());
        }

        System.out.println("최종 우승자 : " + result.toString());
    }
}
