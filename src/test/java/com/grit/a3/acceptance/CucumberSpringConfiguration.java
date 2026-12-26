package com.grit.a3.acceptance;

import io.cucumber.spring.CucumberContextConfiguration;
import org.springframework.boot.test.context.SpringBootTest;

/** 스텝 정의 클래스에서 스프링 빈을 주입받을 수 있게 한다. */
@CucumberContextConfiguration
@SpringBootTest
public class CucumberSpringConfiguration {
}
