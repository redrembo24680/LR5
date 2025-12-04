package com.appliances.ui;

import com.appliances.command.Command;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

// ЦЕ КЛАС-ВИКЛИКАЧ (INVOKER). Він містить мапу команд, але не знає, що вони роблять.
public class ConsoleMenu {
    private Map<String, Command> commands = new LinkedHashMap<>();
    private Map<String, String> descriptions = new LinkedHashMap<>();

    public void addCommand(String key, String desc, Command cmd) {
        commands.put(key, cmd);
        descriptions.put(key, desc);
    }

    public void run() {
        Scanner s = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== МЕНЮ (Command Pattern Skeleton) ===");
            descriptions.forEach((k, v) -> System.out.println(k + ". " + v));
            System.out.print("Вибір: ");
            String key = s.nextLine();

            if (commands.containsKey(key)) {
                commands.get(key).execute(); // Викликаємо метод execute()
            } else {
                System.out.println("Невідома команда.");
            }
        }
    }
}
