# java-racingcar-precourse

## 구현할 기능 목록

- [x] MVC 패키지 구조 설정 (`controller`, `domain`, `view`)


- [x] 입출력 기능 구현
  - [x] 경주할 자동차 이름 입력 안내 문구 출력 ("경주할 자동차 이름을 입력하세요.(이름은 쉼표(,) 기준으로 구분)")
  - [x] 경주 시도할 횟수 입력 안내 문구 출력 ("시도할 횟수는 몇 회인가요?") 
  - [x] `Console.readLine()`으로 `쉼표(,)`로 구분된 자동차 이름(들) 입력받기
    - [x] 5자 이하의 이름만 허용 (초과 시 `IllegalArgumentException`)
    - [x] 이름이 공백이거나 없는 경우 `IllegalArgumentException`
    - [x] 이름이 중복된 경우 `IllegalArgumentException`
  - [x] `Console.readLine()`으로 경주 시도 횟수 입력받기
  - [x] "실행 결과" 문구 출력과 각 경주가 끝날 때마다 모든 자동차의 위치를 출력하기 ("pobi : --") 
    - [x] 경주 간 구분을 위해 한 줄을 띄우기 
  - [x] 가장 많이 전진한 자동차를 우승자로 선정 
  - [x] 우승자가 한 명일 경우 ("최종 우승자 : pobi") 
  - [x] 우승자가 여러 명일 경우 쉼표로 구분해 출력하기 ("최종 우승자 : pobi, jun") 


- [x] 시도 횟수 입력 기능 구현 
  - [x] 1 이상의 숫자만 입력받기 
  - [x] 숫자가 아닌 경우 `IllegalArgumentException` 
  - [x] 0 이하의 숫자인 경우 `IllegalArgumentException` 


- [x] 자동차 경주 진행 기능 구현 
  - [x] 각 자동차는 0-9 사이의 무작위 값을 생성 
  - [x] 무작위 값이 4 이상일 경우 1칸 전진하기 
  - [x] 무작위 값이 3 이하일 경우 전진하지 않고 가만히 있기 
 
 
- [x] 추가적인 예외 처리 기능 구현
  - [x] 사용자의 잘못된 입력 값에 대해 `IllegalArgumentException`

- [x] 테스트 코드 작성하기
  - [x] 구성한 도메인 별 테스트 코드 작성하기 (`Car`, `Cars`, `TryCount`)