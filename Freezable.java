
import club.model.FreezeLimitException;
public interface Freezable {
    int MAX_FREEZE_DAYS = 30;

    void freeze(int days) throws FreezeLimitException;

int FreezablegetFrozenDays();


}


