package semester1.practice13;

import java.util.HashMap;

public class Task_21 {

    static class ConfigManager {

        private HashMap<String, String> params = new HashMap<>();

        public void setParam(String key, String value) {

            if (key != null && !key.trim().isEmpty()
                    && value != null) {
                params.put(key, value);
            }
        }

        public String getParam(String key, String defaultValue) {
            return params.getOrDefault(key, defaultValue);
        }

        public HashMap<String, String> getAllParamsCopy() {
            return new HashMap<>(params);
        }
    }

    public static void main(String[] args) {

        ConfigManager cfg = new ConfigManager();

        cfg.setParam("theme", "dark");
        cfg.setParam("language", "uk");
        cfg.setParam("fontSize", "14");

        System.out.println("Тема: "
                + cfg.getParam("theme", "light"));

        System.out.println("Невідомий параметр: "
                + cfg.getParam("color", "black"));

        HashMap<String, String> copy = cfg.getAllParamsCopy();

        System.out.println("\nКопія налаштувань: " + copy);

        copy.clear();

        System.out.println("Копія після очищення: " + copy);

        System.out.println("Налаштування оригіналу: "
                + cfg.getAllParamsCopy());
    }
}
