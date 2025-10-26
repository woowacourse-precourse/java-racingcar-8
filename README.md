# java-racingcar-8

## 자동차 경주 게임

### 구현할 기능 목록

1. **자동차 클래스 구현**

   - 자동차 이름과 위치를 관리하는 Car 클래스
   - 자동차 전진 로직 (랜덤 값이 4 이상일 때 전진)
   - 자동차 상태 출력 기능
   - 예: "pobi : ----" 형태의 출력

2. **입력 처리 기능**

   - 자동차 이름 입력 (쉼표로 구분)
   - 시도 횟수 입력
   - 입력 값 검증 (자동차 이름 5자 이하, 시도 횟수 숫자)
   - 예: "pobi,woni,jun" => ["pobi", "woni", "jun"]

3. **경주 게임 로직**

   - 주어진 횟수만큼 자동차들을 이동시키는 기능
   - 각 라운드별 결과 출력
   - 최종 우승자 결정 및 출력
   - 공동 우승자 처리

4. **사용자 입출력**

   - Console API를 사용한 입력 처리
   - 차수별 실행 결과 출력
   - 최종 우승자 안내 문구 출력

5. **MVC 패턴 구현**

   - Model: Car
   - View: RacingView
   - Controller: RacingController
   - Validation: InputValidator
   - Constants: GameConstants, MessageConstants, ErrorConstants, OutputConstants, SeparatorConstants (enum)

6. **프로젝트 구조**

   ```
   racingcar/
   ├── Application.java
   ├── constants/          # GameConstants.java, MessageConstants.java, ErrorConstants.java, OutputConstants.java, SeparatorConstants.java
   ├── controller/         # RacingController.java
   ├── model/              # Car.java
   ├── validation/         # InputValidator.java
   └── view/               # RacingView.java
   ```

7. **코드 품질 및 설계**
   - Google Java Style Guide 준수
   - 디미터 법칙 적용
   - 단일 책임 원칙 준수
   - enum을 활용한 상수 관리
   - final 키워드를 통한 불변성 보장
   - .editorconfig를 통한 코드 스타일 통일
