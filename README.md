# java-racingcar-precourse
## 진행 순서 체크리스트
1. [x] docs(readme): 기능 목록/진행 순서 작성
2. [x] feat(domain): Car 생성 및 이름 검증(1~5자)
3. [x] test: Car 이름 검증 테스트(빈값/공백/5자 초과)
4. [x] feat(policy): MovePolicy(기본 n≥4) 추가
5. [x] test: MovePolicy 경계 테스트(3 정지, 4 전진)
6. [ ] feat(io): InputView—자동차 이름 입력/파싱/검증
7. [ ] feat(io): InputView—시도 횟수 입력/검증(정수, ≥1)
8. [ ] feat(domain): RacingGame—시도 횟수만큼 진행(랜덤 주입)
9. [ ] feat(io): OutputView—라운드별 `이름 : ---` 출력
10. [ ] feat(domain): Winners—최대 위치 기반 우승자 목록 계산
11. [ ] feat(io): 최종 우승자 출력(단독/복수)
12. [ ] fix: 잘못된 입력 시 IllegalArgumentException 던지고 main에서 메시지 출력 후 종료
13. [ ] test: 통합—기본 시나리오(테스트 제공값 통과: `pobi,woni`/`1`)
14. [ ] refactor: 들여쓰기 ≤2 유지하도록 메서드/클래스 분리
15. [ ] chore: README 실행/테스트 방법 보강, 사소한 컨벤션 정리

## 기능 요구 요약
- 이름(≤5자, 쉼표 구분)과 시도 횟수 입력
- 0~9 무작위 수가 **4 이상**이면 전진
- 라운드별 결과 및 최종 우승자 출력(복수 가능)
- 잘못된 입력은 `IllegalArgumentException` 후 종료