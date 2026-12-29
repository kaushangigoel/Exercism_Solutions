import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

class FrontDesk {

    public LocalDate membershipEnd(LocalDate start, int months) {
        return start.plus(Period.ofMonths(months));
    }

    public Period membershipLength(LocalDate start, LocalDate end) {
        return Period.between(start,end);
    }

    public long daysLeft(LocalDate today, LocalDate end) {
        long daysThatAreLeft = ChronoUnit.DAYS.between(today,end);
        return daysThatAreLeft>0 ? daysThatAreLeft : 0L;
        }

    public Duration visitDuration(LocalDateTime checkIn, LocalDateTime checkOut) {
        return Duration.between(checkIn,checkOut);
    }

    public String formatVisit(Duration visit) {
        String toReturn="";
        long days,hours,minutes;
        days=visit.toDaysPart();
        hours=visit.toHoursPart();
        minutes=visit.toMinutesPart();
        if(days>0)
            hours+=days*24;
        if(visit.toMinutesPart()>9)
            toReturn=hours+"h "+minutes+"m";
        else
            toReturn=hours+"h 0"+minutes+"m";
        
        return toReturn;
    }
}
