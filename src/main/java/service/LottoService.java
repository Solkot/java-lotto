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

    private Rank verifyRank(Lotto lotto, List<Integer> winningNumbers, int bonus) {
        int matchRank = lotto.countMatch(winningNumbers);
        boolean verifyBonus = lotto.bonusContains(bonus);
        return Rank.of(matchRank, verifyBonus);
    }
}
