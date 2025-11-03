package lotto;

import java.util.List;
import lotto.domain.Lotto;
import lotto.service.LottoService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
    public static void main(String[] args) {
        // 입력 뷰
        InputView inputView = new InputView();

        // 출력 뷰
        OutputView outputView = new OutputView();

        // 로또 서비스 생성
        LottoService lottoService = new LottoService();

        // 로또 구매 금액 입력
        int purchaseAmount = inputView.inputPurchaseAmount();

        // 로또 구매
        List<Lotto> lottos = lottoService.buyLotto(purchaseAmount);

        // 구입한 로또 번호 출력
        outputView.printLottos(lottos);
    }
}
