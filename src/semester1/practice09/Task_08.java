package semester1.practice09;


public class Task_08 {

    static class MedicalRecord {
        private final String patientId;
        private String fullName;
        private int bloodGroup;
        private boolean rhPositive;
        private String[] allergies;

        // Конструктор
        public MedicalRecord(String patientId, String fullName,
                             int bloodGroup, boolean rhPositive,
                             String[] allergies) {

            this.patientId = patientId;
            this.fullName = fullName;

            if (bloodGroup < 1 || bloodGroup > 4) {
                this.bloodGroup = 1;
            } else {
                this.bloodGroup = bloodGroup;
            }

            this.rhPositive = rhPositive;

            if (allergies == null) {
                this.allergies = new String[0];
            } else {
                this.allergies = allergies.clone();
            }
        }

        // Геттери
        public String getPatientId() {
            return patientId;
        }

        public String getFullName() {
            return fullName;
        }

        public void setFullName(String fullName) {
            if (fullName != null && !fullName.trim().isEmpty()) {
                this.fullName = fullName;
            }
        }

        public int getBloodGroup() {
            return bloodGroup;
        }

        public boolean isRhPositive() {
            return rhPositive;
        }

        // Захисне копіювання масиву алергій
        public String[] getAllergies() {
            return allergies.clone();
        }

        // Перевірка алергії
        public boolean hasAllergyTo(String substance) {
            if (substance == null) {
                return false;
            }

            for (String allergy : allergies) {
                if (allergy != null &&
                        allergy.equalsIgnoreCase(substance)) {
                    return true;
                }
            }

            return false;
        }

        // Назва групи крові
        private String getBloodGroupName() {
            switch (bloodGroup) {
                case 1:
                    return "I (0)";
                case 2:
                    return "II (A)";
                case 3:
                    return "III (B)";
                case 4:
                    return "IV (AB)";
                default:
                    return "Невідома";
            }
        }

        @Override
        public String toString() {
            return "MedicalRecord {\n" +
                    "  ID: " + patientId + "\n" +
                    "  ПІБ: " + fullName + "\n" +
                    "  Група крові: " + getBloodGroupName() +
                    (rhPositive ? " Rh+" : " Rh-") + "\n" +
                    "  Алергії: " + String.join(", ", allergies) + "\n" +
                    "}";
        }
    }

    public static void main(String[] args) {

        System.out.println("========== TASK 08: MEDICAL RECORD ==========");

        String[] allergies = {
                "Пилок",
                "Арахіс",
                "Пеніцилін"
        };

        MedicalRecord patient = new MedicalRecord(
                "P001",
                "Іван Петренко",
                2,
                true,
                allergies
        );

        System.out.println("\nМедична картка пацієнта:");
        System.out.println(patient);

        System.out.println("\nПеревірка алергій:");

        System.out.println("Алергія на арахіс: " +
                patient.hasAllergyTo("арахіс"));

        System.out.println("Алергія на молоко: " +
                patient.hasAllergyTo("молоко"));

        System.out.println("\nПеревірка захисного копіювання:");

        allergies[0] = "Вода";

        System.out.println("Зовнішній масив змінено.");
        System.out.println("Алергії пацієнта: " +
                String.join(", ", patient.getAllergies()));

        String[] copiedAllergies = patient.getAllergies();
        copiedAllergies[0] = "Інша речовина";

        System.out.println("Внутрішній масив після зміни копії: " +
                String.join(", ", patient.getAllergies()));

        System.out.println("==============================================");
    }
}
