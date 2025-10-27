# java-racingcar-precourse

# 기능 목록
 1. 자동차 이름을 입력받기
 2. 자동차이름 예외사항 예외처리하기(5자 제한 필요)
 3. 시도할 횟수를 입력 받기위한 출력문 출력, 입력 받기 (정수가 아니면 잘못된 입력으로 예외처리)
 4. 시도횟수 만큼 각 자동차의 주사위를 던지고, 전진시키기, 전진 횟수를 Map에 반영하기
 5. Map을 기반으로 우승자 선별하기, 출력하기

# NsTest
NsTest에 정의된 init
```java
    @BeforeEach //모든 테스트 수행전에 실행 할것
    protected final void init() {
        this.standardOut = System.out; //기존 표준 출력을 저장해놓는다 나중에 여기에 한번에 출력하기 위해서
        this.captor = new ByteArrayOutputStream(); // 출력을 가로채서 담을 ByteStream을 정의한다, 출력 내용을 검증하기 위해서
        System.setOut(new PrintStream(this.captor)); //출력을 가로챈다!
    }
```
NsTest에 정의된 run
```java
    protected final void run(String... args) {
        try {
            this.command(args); //입력 stream 설정 (배열로 전달 된 여러 입력 값을 개행 시켜서 실제 입력처럼 만들기)
            this.runMain(); //NsTest를 상속한 클래스에서 구현한 메인 Test를 실행해라
        } finally {
            Console.close(); //Console 클래스 안의 Scanner 자원 종료
        }

    }
```
NsTest에 정의된  command
```java
    private void command(String... args) {
        byte[] buf = String.join("\n", args).getBytes(); 
        System.setIn(new ByteArrayInputStream(buf));
    }
```
1. 배열로 전달된 배열을 개행시켜서 하나의 문자열로 만들기
2. String -> Byte 
3. System.in에 설정 실제 사용자가 입력한것 처럼
Console 라이브러리는 System.in에서 입력을 받아오기 때문에 System.setIn을 하면 실제 사용자가 입력한것과 같은 효과

```java
public class Console {
    private static Scanner scanner;

    private Console() {
    }

    public static String readLine() {
        return getInstance().nextLine();
    }

    public static void close() {
        if (scanner != null) {
            scanner.close();
            scanner = null;
        }

    }

    private static Scanner getInstance() {
        if (scanner == null) {
            scanner = new Scanner(System.in); // => 요기서
        }

        return scanner;
    }
}
```
NsTest에 정의된 output

```java
    protected final String output() {
        return this.captor.toString().trim(); //가로챈 출력을 반환
    }
```
