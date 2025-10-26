# java-racingcar-precourse

## 구현할 기능 목록
1. 자동차 클래스 생성
    ```java
    public class Car {
        private String name;
        private int distance; // 현재까지 이동한 거리(초기값 0)
    
        public void move(int); // 이동 로직 수행
        private boolean isMove(int); // 이동할 수 있는지 검사
        public printResult(); // 이름 : "-" 형식으로 출력
   
        public static List<Car> generateCars(List<String>); // 이름을 입력받아 Car 인스턴스들을 생성
    }
    ```
2. 문자열 입력 및 파싱:
   - InputHandler: 문자열 입력
   - Validator: 문자열 검증 및 파싱을 담당하는 클래스
4. 경주 게임 실행 메서드 생성: race();
5. 최종 우승자 출력 메서드 생성: printAnswer();