import java.time.LocalDate;
import java.time.LocalDateTime;

public class Gigasecond {

    private LocalDateTime result;
    
    public Gigasecond(LocalDate moment) {
        result=moment.atStartOfDay().plusSeconds(1_000_000_000L);
    }

    public Gigasecond(LocalDateTime moment) {
        result=moment.plusSeconds(1_000_000_000L);
    }

    public LocalDateTime getDateTime() {
        return result;
    }
}
