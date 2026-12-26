# Phase1 TASK A3 - 실시간 농구 스코어보드

## 도메인

- **도메인**: 스포츠 (농구)
- **관심 영역**: 실시간 스코어보드
- **선택 이유**: 스포츠 앱을 만들고 싶어서

## 기술 스택

| 항목 | 버전 |
|---|---|
| Java | 25 (LTS) |
| Spring Boot | 3.5.16 |
| 단위 테스트 | JUnit 5.14.2, Mockito 5.17.0, AssertJ 3.27.7 |
| 인수 테스트(BDD) | Cucumber-JVM 7.34.9 (Gherkin) |
| 빌드 도구 | Gradle 9.9.4 (wrapper) |

### Gradle을 선택한 이유

- 익숙한 도구라 테스트 작성에 집중할 수 있다.
- toolchain으로 Java 25를 자동으로 내려받아 누구나 같은 환경에서 빌드할 수 있다.
- 바뀐 부분만 다시 빌드해 테스트를 자주 실행하기 좋다.

## 테스트 실행

```bash
./gradlew test
```

- 단위 테스트: `src/test/java/com/grit/a3/`
- 인수 테스트 시나리오: `src/test/resources/features/`
- 인수 테스트 스텝: `src/test/java/com/grit/a3/acceptance/`
- 인수 테스트 리포트: `build/reports/cucumber.html`
