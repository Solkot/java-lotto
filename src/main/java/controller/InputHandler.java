package controller;

public class InputHandler {

    public int validateMoneyOnlyNumber(String money) {
        try {
            return Integer.parseInt(money);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자만 입력해 주세요.");
        }
    }

    private void validateMoneyAmount(int amount) {
        if (amount <= 0 || amount % 1000 != 0) {
            throw new IllegalArgumentException("[ERROR] 구입 금액은 1,000원 단위의 양수여야 합니다.");
        }
    }

    public int validateMoney(String moneyStr) {
        int moneyInt = validateMoneyOnlyNumber(moneyStr);
        validateMoneyAmount(moneyInt);
        return moneyInt;
    }
}
