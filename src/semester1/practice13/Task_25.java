package semester1.practice13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Task_25 {

    public static void addStudentToGroup(
            HashMap<String, ArrayList<String>> groups,
            String groupName, String studentName) {

        if (!groups.containsKey(groupName)) {
            groups.put(groupName, new ArrayList<>());
        }

        groups.get(groupName).add(studentName);
    }

    public static void main(String[] args) {

        HashMap<String, ArrayList<String>> groups = new HashMap<>();

        addStudentToGroup(groups, "КН-11", "Анна");
        addStudentToGroup(groups, "КН-11", "Олег");

        addStudentToGroup(groups, "КН-12", "Марія");
        addStudentToGroup(groups, "КН-12", "Іван");

        addStudentToGroup(groups, "ІПЗ-11", "Тетяна");
        addStudentToGroup(groups, "ІПЗ-11", "Максим");

        System.out.println("Список груп:\n");

        for (Map.Entry<String, ArrayList<String>> entry
                : groups.entrySet()) {

            System.out.println("Група: " + entry.getKey());

            System.out.println("Студенти: " + entry.getValue());

            System.out.println("Кількість студентів: "
                    + entry.getValue().size());

            System.out.println();
        }
    }
}
