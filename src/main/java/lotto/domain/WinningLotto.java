package lotto.domain;

import java.util.List;

public class WinningLotto {

  private final Lotto winningLotto;
  private final int bonusNumber;

  public WinningLotto(List<Integer> winningNumbers, int bonusNumber) {
    this.winningLotto = new Lotto(winningNumbers);
    this.bonusNumber = bonusNumber;
  }

  private void validate(List<Integer> winningNumbers, int bonusNumber) {
    // 당첨 번호와 보너스 번호 중복 검증
    if (winningNumbers.contains(bonusNumber)) {
      throw new IllegalArgumentException("[ERROR] 보너스 번호는 당첨 번호와 중복될 수 없습니다.");
    }
  }

  public Lotto getWinningLotto() {
    return winningLotto;
  }

  public int getBonusNumber() {
    return bonusNumber;
  }
}
