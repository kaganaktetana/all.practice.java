package semester1.practice09;

public class Task_22 {

    public static class CourseModule {
        private final String topic;
        private final int lectureHours;
        private final int practiceHours;
        private double maxScore;

        public CourseModule(String topic, int lectureHours,
                            int practiceHours, double maxScore) {
            this.topic = topic;
            this.lectureHours = Math.max(0, lectureHours);
            this.practiceHours = Math.max(0, practiceHours);
            this.maxScore = Math.max(0, maxScore);
        }

        public int getTotalHours() {
            return lectureHours + practiceHours;
        }

        public double getMaxScore() {
            return maxScore;
        }

        @Override
        public String toString() {
            return topic + ": " + lectureHours +
                    " lecture hours, " + practiceHours +
                    " practice hours, max score: " + maxScore;
        }
    }

    public static class UniversityCourse {
        private final String courseTitle;
        private final CourseModule[] modules;
        private int moduleCount;

        public UniversityCourse(String courseTitle, int capacity) {
            this.courseTitle = courseTitle;
            this.modules = new CourseModule[Math.max(0, capacity)];
            this.moduleCount = 0;
        }

        public boolean addModule(CourseModule module) {
            if (module == null || moduleCount >= modules.length) {
                return false;
            }

            modules[moduleCount++] = module;
            return true;
        }

        public double calculateCredits() {
            int totalHours = 0;

            for (int i = 0; i < moduleCount; i++) {
                totalHours += modules[i].getTotalHours();
            }

            return totalHours / 30.0;
        }

        public boolean hasValidScore() {
            double totalScore = 0;

            for (int i = 0; i < moduleCount; i++) {
                totalScore += modules[i].getMaxScore();
            }

            return Math.abs(totalScore - 100.0) < 0.000001;
        }

        @Override
        public String toString() {
            StringBuilder result = new StringBuilder(
                    "Course: " + courseTitle + "\n"
            );

            for (int i = 0; i < moduleCount; i++) {
                result.append(modules[i]).append("\n");
            }

            result.append("ECTS credits: ")
                    .append(calculateCredits());
            result.append("\nScore is 100: ")
                    .append(hasValidScore());

            return result.toString();
        }
    }

    public static void main(String[] args) {

        UniversityCourse course =
                new UniversityCourse("Java Programming", 4);

        CourseModule module1 =
                new CourseModule("Encapsulation", 15, 15, 25);

        CourseModule module2 =
                new CourseModule("Composition", 20, 10, 25);

        CourseModule module3 =
                new CourseModule("Inheritance", 15, 15, 30);

        CourseModule module4 =
                new CourseModule("Polymorphism", 10, 20, 20);

        course.addModule(module1);
        course.addModule(module2);
        course.addModule(module3);
        course.addModule(module4);

        System.out.println(course);
    }
}
