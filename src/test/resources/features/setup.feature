Feature: 인수 테스트 환경 확인

  Scenario: Cucumber가 스프링 컨텍스트와 함께 동작한다
    Given 스프링 애플리케이션이 실행되어 있다
    When 애플리케이션 빈을 조회한다
    Then 빈이 존재한다
