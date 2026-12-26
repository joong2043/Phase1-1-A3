package com.grit.a3;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.BDDMockito.given;

import java.util.function.Supplier;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

/** 환경 확인용. 실제 단위 테스트를 작성하면 삭제한다. */
@ExtendWith(MockitoExtension.class)
class UnitTestSetupTest {

    @Mock
    private Supplier<String> supplier;

    @Test
    @DisplayName("JUnit 5, Mockito, AssertJ가 Java 24 이상에서 동작한다")
    void unitTestStackWorks() {
        given(supplier.get()).willReturn("ready");

        assertThat(supplier.get()).isEqualTo("ready");
        assertThat(Runtime.version().feature()).isGreaterThanOrEqualTo(24);
    }
}
