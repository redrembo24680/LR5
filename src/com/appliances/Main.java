package com.appliances;

import com.appliances.command.*;
import com.appliances.service.ApartmentService;
import com.appliances.ui.ConsoleMenu;

public class Main {
    public static void main(String[] args) {
        // 1. Створюємо Отримувача (Receiver)
        ApartmentService service = new ApartmentService();

        // 2. Створюємо Виклику (Invoker)
        ConsoleMenu menu = new ConsoleMenu();

        // 3. Створюємо та реєструємо Команди (Commands)
        menu.addCommand("1", "Додати прилад", new AddApplianceCommand(service));
        menu.addCommand("2", "Видалити прилад", new RemoveApplianceCommand(service));
        menu.addCommand("3", "Показати список", new ShowAppliancesCommand(service));
        menu.addCommand("4", "Порахувати споживання", new CalculatePowerCommand(service));
        menu.addCommand("5", "Сортувати за потужністю", new SortAppliancesCommand(service));
        menu.addCommand("6", "Знайти за діапазоном", new FindApplianceCommand(service));
        menu.addCommand("7", "Ввімкнути/Вимкнути прилад", new SwitchPowerCommand(service));

        menu.addCommand("0", "Вихід", new ExitCommand());

        // 4. Запускаємо програму
        menu.run();
    }
}
