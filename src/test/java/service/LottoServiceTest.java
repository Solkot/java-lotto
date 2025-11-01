package service;

import lotto.Lotto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.junit.jupiter.api.Assertions.*;

class LottoServiceTest {

    @DisplayName("getLotto : 1-45 범위 내 올바르게 생성되는지 확인")
    @Test
    void getLottoTest() {
        // when
        List<Integer> lottoList = new LottoService().getLotto();
        // then
        assertThatCode(() -> new Lotto(lottoList))
                .doesNotThrowAnyException();
    }

    @DisplayName("publishLottos : Lotto 발행이 설정된 개수만큼 되는지 확인")
    @Test
    void publishLottosTest() {
        // when
        int publishCount = 8;

        // then
        assertThatCode(() -> new LottoService().publishLottos(publishCount))
                .doesNotThrowAnyException();
        assertThat(new LottoService().publishLottos(publishCount).size())
                .isEqualTo(8);
    }
}