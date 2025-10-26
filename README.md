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
3. 레이스를 진행하는 RacingGame 클래스 생성
   ```java
   public class RacingGame { 
       private final IntSupplier rng;
       private List<Car> cars;
       private int attempts;
   
       public RacingGame(IntSupplier rng) {
           this.rng = Objects.requireNonNull(rng);
           this.cars = Car.generateCars(inputName());
           this.attempts = inputNumber();
       }
   
       public void playRoundAndShowDistance(List<Car> cars); // 라운드 진행 및 현재까지 나아간 거리 출력
   
       public void play(); // 레이싱 게임 시작
       
       public void getWinner(); // 우승자 출력
   }
   ```