# java-racingcar-precourse

## 핵심 기능
    
    자동차 이름 입력 (쉼표 ,로 구분)
    
    이름 유효성 검사 (5자 이하, 중복 허용)
    
    이동 횟수 입력
    
    각 라운드별 이동 결과 출력
    
    전진 조건: Randoms.pickNumberInRange(0, 9) → 4 이상일 때 전진
    
    최종 우승자 계산 및 출력 (공동 우승 가능)
    
    잘못된 입력 시 IllegalArgumentException 발생 후 종료

## 프로그램 구조
    src
    ├─ racingcar
    │  ├─ Application.java          # main() 실행 진입점
    │  ├─ domain
    │  │  ├─ Car.java               # 자동차 객체 (이름, 위치, 이동 로직)
    │  │  ├─ Cars.java              # 자동차 리스트 및 우승자 계산 관리
    │  ├─ controller
    │  │  └─ RacingGame.java        # 전체 게임 흐름 제어
    │  ├─ view
    │  │  ├─ InputView.java         # 사용자 입력 처리
    │  │  ├─ OutputView.java        # 출력 담당
    │  └─ util
    │     └─ RandomUtil.java        # Randoms.pickNumberInRange() 캡슐화
    └─ test
        ├─ domain
        │  ├─ CarTest.java           # 자동차 이동 로직 테스트
        │  ├─ CarsTest.java          # 우승자 판별 테스트
        └─ controller
            └─ RacingGameTest.java    # 전체 게임 흐름 테스트

## 예외 처리 조건
    1. 자동차 이름 : 5자 초과
    2. 자동차 이름 : 공백 포함 또는 빈 문자열
    3. 시도 횟수 : 음수 또는 숫자 아님
    -> IllegalArgumentException

## 사용 라이브러리
    camp.nextstep.edu.missionutils.Randoms
    camp.nextstep.edu.missionutils.Console  
    
