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

    public LetterStatus getStatus(int position) {
        return statuses.get(position);
    }

    public boolean isWin() {
        for (LetterStatus status : statuses) {
            if (status != LetterStatus.CORRECT) {
                return false;
            }
        }
        return true;
    }
}
