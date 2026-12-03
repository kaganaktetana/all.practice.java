package semester1.practice13;

import java.util.HashMap;
import java.util.HashSet;

public class Task_26 {

    public static void registerVisitor(
            HashMap<String, HashSet<String>> map,
            String event, String visitor) {

        if (!map.containsKey(event)) {
            map.put(event, new HashSet<>());
        }

        map.get(event).add(visitor);
    }

    public static void main(String[] args) {

        HashMap<String, HashSet<String>> eventVisitors =
                new HashMap<>();

        registerVisitor(eventVisitors, "Java Meetup", "Анна");
        registerVisitor(eventVisitors, "Java Meetup", "Олег");
        registerVisitor(eventVisitors, "Java Meetup", "Марія");
        registerVisitor(eventVisitors, "Java Meetup", "Анна");

        registerVisitor(eventVisitors, "Hackathon", "Анна");
        registerVisitor(eventVisitors, "Hackathon", "Іван");
        registerVisitor(eventVisitors, "Hackathon", "Олег");
        registerVisitor(eventVisitors, "Hackathon", "Іван");

        System.out.println("Відвідувачі Java Meetup: "
                + eventVisitors.get("Java Meetup"));

        System.out.println("Відвідувачі Hackathon: "
                + eventVisitors.get("Hackathon"));

        HashSet<String> commonVisitors =
                new HashSet<>(eventVisitors.get("Java Meetup"));

        commonVisitors.retainAll(eventVisitors.get("Hackathon"));

        System.out.println("\nСпільні відвідувачі: " + commonVisitors);
    }
}
