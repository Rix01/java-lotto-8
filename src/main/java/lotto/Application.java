package lotto;

import java.util.List;
import java.util.Map;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.service.WinningService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();          // 입력 뷰
        OutputView outputView = new OutputView();       // 출력 뷰
        LottoService lottoService = new LottoService(); // 로또 서비스 생성
        WinningService winningService = new WinningService(); // 당첨 통계

        // 로또 구매 금액 입력
        int purchaseAmount = readPurchaseAmount(inputView);

        // 로또 구매
        List<Lotto> lottos = lottoService.buyLotto(purchaseAmount);

        // 구입한 로또 번호 출력
        outputView.printLottos(lottos);

        // 당첨 번호 입력
        List<Integer> winningNumbers = readWinningNumbers(inputView);
        int bonusNumber = readBonusNumber(inputView);

        // 당첨 로또 생성
        WinningLotto winningLotto = new WinningLotto(winningNumbers, bonusNumber);

        // 당첨 통계 계산
        Map<LottoRank, Integer> countWinningPerRank = winningService.countWinningPerRank(lottos, winningLotto);

        // 당첨 통계 출력
        outputView.printWinningStatistics(countWinningPerRank);

        // 총 수익률 계산 및 출력
        double totalProfit = winningService.calculateProfit(countWinningPerRank, purchaseAmount);
        outputView.printProfit(totalProfit);
    }

    private static int readPurchaseAmount(InputView inputView) {
        try {
            return inputView.inputPurchaseAmount();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return readPurchaseAmount(inputView);
        }
    }

    private static List<Integer> readWinningNumbers(InputView inputView) {
        try {
            return inputView.inputWinningNumbers();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return readWinningNumbers(inputView);
        }
    }

    private static int readBonusNumber(InputView inputView) {
        try {
            return inputView.inputBonusNumber();
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return readBonusNumber(inputView);
        }
    }
}
