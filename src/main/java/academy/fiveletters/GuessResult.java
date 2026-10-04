package academy.fiveletters;

import java.util.List;

public class GuessResult {

    private final List<LetterStatus> statuses;

    public GuessResult(List<LetterStatus> statuses) {
        this.statuses = List.copyOf(statuses);
    }

    public List<LetterStatus> getStatuses() {
        return statuses;
    }

    /** Вернуть статус буквы на конкретной позиции (0..4). */
    public LetterStatus getStatus(int position) {
        return statuses.get(position);
    }

    /** Победа: все пять букв угаданы на своих местах. */
    public boolean isWin() {
        for (LetterStatus status : statuses) {
            if (status != LetterStatus.CORRECT) {
                return false;
            }
        }
        return true;
    }
}
