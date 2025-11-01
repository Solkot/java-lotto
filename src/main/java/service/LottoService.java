package service;

import camp.nextstep.edu.missionutils.Randoms;
import lotto.Lotto;

import java.util.List;
import java.util.stream.Collectors;

public class LottoService {
    public List<Integer> getLotto(){
        return Randoms.pickUniqueNumbersInRange(1, 45, 6)
                .stream()
                .sorted()
                .collect(Collectors.toList());
    }

    public List<Lotto> publishLottos(int count) {
        return java.util.stream.IntStream.range(0, count)
                .mapToObj(i -> new Lotto(getLotto()))
                .collect(Collectors.toList());
    }

}
