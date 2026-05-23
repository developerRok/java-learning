package com.shippinglot.learning;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class AppTest {

    @Test
    @DisplayName("true her zaman true olmalı")
    void shouldAnswerWithTrue() {
        assertThat(true).isTrue();
    }
}
