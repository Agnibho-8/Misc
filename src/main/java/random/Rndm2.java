package random;
import java.util.*;
public class Rndm2 {
        public static void main(String[] args) {
            Date timeStart = null;
            Date timeEnd = null;

            timeStart = getTimeStartOrDefault(timeStart);
            timeEnd = getTimeEndOrDeafult(timeEnd);

            System.out.println("timeStart: " + timeStart);
            System.out.println("timEnd " + timeEnd);
        }

    private static Date getTimeStartOrDefault(Date timeStart) {
        if (timeStart == null) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.DAY_OF_MONTH, -7);
            timeStart = calendar.getTime();
        }
        return timeStart;
    }

    private static Date getTimeEndOrDeafult(Date timeEnd) {
        if (timeEnd == null) {
            timeEnd = new Date();
        }
        return timeEnd;
    }
    }

