package semester1.practice13;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class Task_19 {

    static class Student {

        private String id;
        private String fullName;
        private double gpa;

        public Student(String id, String fullName, double gpa) {
            this.id = id;
            this.fullName = fullName;
            this.gpa = gpa;
        }

        public String getId() {
            return id;
        }

        public String getFullName() {
            return fullName;
        }

        public double getGpa() {
            return gpa;
        }

        public void setGpa(double gpa) {
            this.gpa = gpa;
        }

        @Override
        public String toString() {
            return fullName + ", GPA: " + gpa;
        }
    }

    public static void main(String[] args) {

        HashMap<String, Student> registry = new HashMap<>();

        Student s1 = new Student("ST-101", "Іван Петренко", 85.5);
        Student s2 = new Student("ST-102", "Анна Коваленко", 55.0);
        Student s3 = new Student("ST-103", "Олег Мельник", 72.0);
        Student s4 = new Student("ST-104", "Марія Шевченко", 45.0);

        registry.put(s1.getId(), s1);
        registry.put(s2.getId(), s2);
        registry.put(s3.getId(), s3);
        registry.put(s4.getId(), s4);

        System.out.println("Початковий реєстр: " + registry);

        Student found = registry.get("ST-102");

        if (found != null) {
            System.out.println("\nЗнайдений студент: " + found);

            found.setGpa(90.0);

            System.out.println("Оновлений GPA: " + found.getGpa());
        }

        Iterator<Map.Entry<String, Student>> iterator =
                registry.entrySet().iterator();

        while (iterator.hasNext()) {

            Map.Entry<String, Student> entry = iterator.next();

            if (entry.getValue().getGpa() < 60.0) {
                iterator.remove();
            }
        }

        System.out.println("\nРеєстр після видалення:");
        System.out.println(registry);
    }
}
