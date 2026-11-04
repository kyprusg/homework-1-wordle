package academy.fiveletters;

public enum LetterStatus {
    CORRECT("\u2705"),
    PRESENT("\uD83D\uDFE1"),
    ABSENT("\u274C");

    private final String symbol;

    LetterStatus(String symbol) {
        this.symbol = symbol;
    }

    public String getSymbol() {
        return symbol;
    }
}
