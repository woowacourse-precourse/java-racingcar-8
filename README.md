# java-racingcar-precourse

## 구현할 기능 목록
1. 자동차 클래스 생성
    ```java
    public class Car {
        private String name;
        private int distance; // 현재까지 이동한 거리
    
        public void move(int); // 이동 로직 수행
        private boolean isMove(int); // 이동할 수 있는지 검사
        public printResult(); // 이름 : "-" 형식으로 출력
    }
    ```
2. 문자열 입력 메서드 생성: input()
3. 문자열 파싱 및 인스턴스 생성 메서드 생성: parseInput()
4. 경주 게임 실행 메서드 생성: race();
5. 최종 우승자 출력 메서드 생성: printAnswer();