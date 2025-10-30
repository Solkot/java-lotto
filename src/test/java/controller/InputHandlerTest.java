package controller;

import lotto.Lotto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class InputHandlerTest {
    @BeforeEach
    public void setUp() {

    }

    InputHandler inputHandler = new InputHandler();

    @DisplayName("입력된 로또 구입 금액에 문자가 섞여있을때")
    @Test
    public void validateMoneyNotOnlyNumberTest() {
        // given
        String money = "1000a";

        // then
        assertThatThrownBy(() -> inputHandler.validateMoneyOnlyNumber(money))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @DisplayName("입력된 로또 구입 금액이 숫자만으로 구성되어 있을때")
    @Test
    public void validateMoneyOnlyNumberTest() {
        // given
        String money = "1000";

        // then
        assertThat(inputHandler.validateMoneyOnlyNumber(money)).isEqualTo(1000);
    }

}
