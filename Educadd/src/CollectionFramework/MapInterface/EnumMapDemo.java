package CollectionFramework.MapInterface;

import java.util.EnumMap;
import java.util.Map;

public class EnumMapDemo {
    public static void main(String[] args) {
        Map<Day, String>  map = new EnumMap<>(Day.class);
        map.put(Day.FRIDAY, "Gym"); //add element in map
        System.out.println(Day.THURSDAY.ordinal());
        map.put(Day.MONDAY, "School");
        map.put(Day.TUESDAY, "Park");
        map.put(Day.WEDNESDAY, "Temple");
        map.put(Day.SATURDAY, "Movie");
        map.put(Day.SUNDAY, "Party");
        System.out.println(map);
    }
}

enum Day{
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY

}
enum Month{
    JANUARY, FEBRUARY, MARCH, APRIL
}
