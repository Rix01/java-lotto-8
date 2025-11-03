package lotto;

import java.util.List;
import java.util.Map;
import lotto.controller.LottoController;
import lotto.domain.Lotto;
import lotto.domain.LottoRank;
import lotto.domain.WinningLotto;
import lotto.service.LottoService;
import lotto.service.WinningService;
import lotto.view.InputView;
import lotto.view.OutputView;

public class Application {
  public static void main(String[] args) {
    LottoController lottoController = new LottoController();
    lottoController.run();
  }
}
