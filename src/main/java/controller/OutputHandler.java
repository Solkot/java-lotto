package controller;

import lotto.Lotto;
import service.Rank;

import java.util.List;
import java.util.Map;

public class OutputHandler {

    public void printLottos(List<Lotto> lottos) {
        System.out.println(lottos.size() + "개를 구매했습니다.");
        lottos.forEach(lotto -> System.out.println(lotto.getNumbers()));
    }
}
