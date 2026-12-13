import java.util.*; // -> date
import java.text.*; // -> Format
// 17-Nov-2026

class Today{
    public static void main(){
        Date currentTime = new Date();
    
        SimpleDateFormat date = new SimpleDateFormat("dd-MMM-yyyy");
        SimpleDateFormat day = new SimpleDateFormat("EEEE");

        System.out.println("Today's Date: " + date.format(currentTime));
        System.out.println("Today's Day: " + day.format(currentTime));
    }
}