public class Main {
    public static void main(String[] args) {
        // Переменные для входных данных
        int initialBalance = 100; // Начальный счет клиента
        int replenishmentAmount = 1100; // Сумма пополнения

        // Параметры программы
        int bonusThreshold = 1000; // Порог для начисления бонусов
        int bonusPerHundred = 1; // Бонус за каждые 100 рублей
        int bonusStep = 100; // Шаг для расчета бонусов

        // Переменная для хранения бонусных рублей
        int bonusRubles = 0;

        // Проверяем, превысила ли сумма пополнения порог
        if (replenishmentAmount > bonusThreshold) {
            // Рассчитываем бонусные рубли
            bonusRubles = (replenishmentAmount / bonusStep) * bonusPerHundred;
        }

        // Рассчитываем итоговый счет
        int finalBalance = initialBalance + replenishmentAmount + bonusRubles;

        // Выводим результаты
        System.out.println("Начальный счет: " + initialBalance + " рублей");
        System.out.println("Сумма пополнения: " + replenishmentAmount + " рублей");
        System.out.println("Бонусные рубли: " + bonusRubles + " рублей");
        System.out.println("Итоговый счет: " + finalBalance + " рублей");
    }
}