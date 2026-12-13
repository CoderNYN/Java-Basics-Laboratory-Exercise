import java.time.*;

class Birthday{
    public static void main(){
        LocalDate date = LocalDate.of(2008, 9, 7); //-> (year, months, date)
        LocalTime time = LocalTime.of(8, 30); //-> (hour, minutes)

        System.out.println("Birth Date : " + date);
        System.out.println("Birth Time : " + time);
        System.out.println("Birth Day  : " + date.getDayOfWeek());
    }
}