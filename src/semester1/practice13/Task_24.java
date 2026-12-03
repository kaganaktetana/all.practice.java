package semester1.practice13;

import java.util.HashMap;

public class Task_24 {

    interface Command {
        void execute();
    }

    static class HelpCommand implements Command {

        @Override
        public void execute() {
            System.out.println("Доступні команди: /help, /status, /version");
        }
    }

    static class StatusCommand implements Command {

        @Override
        public void execute() {
            System.out.println("Статус системи: працює нормально.");
        }
    }

    static class VersionCommand implements Command {

        @Override
        public void execute() {
            System.out.println("Версія програми: 1.0");
        }
    }

    public static void main(String[] args) {

        HashMap<String, Command> commands = new HashMap<>();

        commands.put("/help", new HelpCommand());
        commands.put("/status", new StatusCommand());
        commands.put("/version", new VersionCommand());

        String[] input = {
                "/help", "/status", "/unknown", "/version"
        };

        for (String name : input) {

            System.out.println("\nКоманда: " + name);

            Command cmd = commands.get(name);

            if (cmd != null) {
                cmd.execute();
            } else {
                System.out.println("Невідома команда!");
            }
        }
    }
}
