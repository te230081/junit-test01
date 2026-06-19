package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class CalcTest {

    static Calc calc = null;

    @BeforeAll
    static void テスト前処理() {
        calc = new Calc();
    }

    @Test
    void addテスト_正常() {
        assertEquals(calc.add(1, 3), 4);
    }

    @Test
    void subテスト_正常() {
        assertThat(calc.sub(5, 3)).isEqualTo(2);
    }

    @Test
    void divテスト_正常() {
        assertThat(calc.div(6, 2)).isEqualTo(3);
    }

    @Test
    void multテスト_正常() {
        assertThat(calc.mult(3, 4)).isEqualTo(12);
    }

    @Test
    void divテスト_異常_ゼロ除算() {
        assertThatThrownBy(() -> {
            calc.div(4, 0);
        })
        .isInstanceOf(ArithmeticException.class)
        .hasMessageContaining("by zero");
    }

    @AfterAll
    static void テスト後処理() {
        calc = null;
    }
}