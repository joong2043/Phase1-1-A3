package com.grit.a3.acceptance;

import static org.assertj.core.api.Assertions.assertThat;

import com.grit.a3.Application;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.springframework.context.ApplicationContext;

/** 환경 확인용. 실제 스텝을 작성하면 setup.feature와 함께 삭제한다. */
public class SetupSteps {

    private final ApplicationContext context;
    private Application application;

    public SetupSteps(ApplicationContext context) {
        this.context = context;
    }

    @Given("스프링 애플리케이션이 실행되어 있다")
    public void applicationIsRunning() {
        assertThat(context).isNotNull();
    }

    @When("애플리케이션 빈을 조회한다")
    public void findApplicationBean() {
        application = context.getBean(Application.class);
    }

    @Then("빈이 존재한다")
    public void beanExists() {
        assertThat(application).isNotNull();
    }
}
