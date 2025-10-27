# java-racingcar-precourse

##  과제 후기
이번 미션은 솔직히 크게 어렵진 않았는데, 그래도 다른 사람들처럼 클래스를 나누고 역할을 분리해서 구현해봤습니다.  
확장성도 좀 고려하면서 구조를 짜봤고 테스트 코드도 직접 활용해보고 싶어서 GPT한테 진행 순서를 만들어 달라고 한 다음 제 스타일에 맞게 수정하면서 진행을 해봤습니다.  
그렇게 하다 보니 기능 단위로 커밋하는 흐름이 좀 익숙해졌고 테스트를 통해 동작을 확인하면서 구현하는 게 확실히 편하다는 걸 느낀 미션이었던 거 같습니다~~

## 진행 순서 체크리스트
1. [x] docs(readme): 기능 목록/진행 순서 작성
2. [x] feat(domain): Car 생성 및 이름 검증(1~5자)
3. [x] test: Car 이름 검증 테스트(빈값/공백/5자 초과)
4. [x] feat(policy): MovePolicy(기본 n≥4) 추가
5. [x] test: MovePolicy 경계 테스트(3 정지, 4 전진)
6. [x] feat(io): InputView—자동차 이름 입력/파싱/검증
7. [x] feat(io): InputView—시도 횟수 입력/검증(정수, ≥1)
8. [x] feat(domain): RacingGame—시도 횟수만큼 진행(랜덤 주입)
9. [x] feat(io): OutputView—라운드별 `이름 : ---` 출력
10. [x] feat(domain): Winners—최대 위치 기반 우승자 목록 계산
11. [x] feat(io): 최종 우승자 출력(단독/복수)
12. [x] fix: 잘못된 입력 시 IllegalArgumentException 던지고 main에서 메시지 출력 후 종료
13. [x] test: 통합—기본 시나리오(테스트 제공값 통과: `pobi,woni`/`1`)
14. [x] refactor: 메서드로 분리해 가독성 높이기

## 기능 요구 요약
- 이름(≤5자, 쉼표 구분)과 시도 횟수 입력
- 0~9 무작위 수가 **4 이상**이면 전진
- 라운드별 결과 및 최종 우승자 출력(복수 가능)
- 잘못된 입력은 `IllegalArgumentException` 후 종료

