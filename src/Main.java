import task1.Task1;
import task2.Task2;
import task3.Task3;
import task3.DeviceType;
import task4.Task4;

public class Main
{
    public static void main(String[] args)
    {
        System.out.println("=== ЗАДАНИЕ 1 ===");
        testTask1();

        System.out.println("\n=== ЗАДАНИЕ 2 ===");
        testTask2();

        System.out.println("\n=== ЗАДАНИЕ 3 ===");
        testTask3();

        System.out.println("\n=== ЗАДАНИЕ 4 ===");
        testTask4();
    }

    private static void testTask1()
    {
        Task1 task1 = new Task1(50);

        System.out.println("Сгенерированные числа: " + task1.getNumbers());
        System.out.println("Количество положительных: " + task1.countPositive());
        System.out.println("Количество отрицательных: " + task1.countNegative());
        System.out.println("Количество двухзначных: " + task1.countTwoDigit());
        System.out.println("Количество зеркальных чисел: " + task1.countMirrorNumbers());
    }

    private static void testTask2()
    {
        Task2 task2 = new Task2();

        System.out.println("Все продукты: " + task2.showAllProducts());
        System.out.println("Продукты с названием < 5 символов: " + task2.showProductsWithShortName());
        System.out.println("Количество 'Apple': " + task2.countProductOccurrences("Apple"));
        System.out.println("Количество 'Bread': " + task2.countProductOccurrences("Bread"));
        System.out.println("Количество продуктов на 'B': " + task2.countProductsStartingWith('B'));
        System.out.println("Количество продуктов на 'M': " + task2.countProductsStartingWith('M'));
    }

    private static void testTask3()
    {
        Task3 task3 = new Task3();

        System.out.println("Все устройства:");
        task3.showAllDevices().forEach(System.out::println);

        System.out.println("\nУстройства черного цвета:");
        task3.showDevicesByColor("Black").forEach(System.out::println);

        System.out.println("\nУстройства 2023 года:");
        task3.showDevicesByYear(2023).forEach(System.out::println);

        System.out.println("\nУстройства дороже 1000:");
        task3.showDevicesMoreExpensiveThan(1000).forEach(System.out::println);

        System.out.println("\nСмартфоны:");
        task3.showDevicesByType(DeviceType.SMARTPHONE).forEach(System.out::println);

        System.out.println("\nУстройства 2022-2023 годов:");
        task3.showDevicesByYearRange(2022, 2023).forEach(System.out::println);
    }

    private static void testTask4()
    {
        Task4 task4 = new Task4();

        System.out.println("Все проекторы:");
        task4.showAllProjectors().forEach(System.out::println);

        System.out.println("\nПроекторы Epson:");
        task4.showProjectorsByManufacturer("Epson").forEach(System.out::println);

        System.out.println("\nПроекторы текущего года:");
        task4.showCurrentYearProjectors().forEach(System.out::println);

        System.out.println("\nПроекторы дороже 800:");
        task4.showProjectorsMoreExpensiveThan(800).forEach(System.out::println);

        System.out.println("\nПроекторы по цене (возрастание):");
        task4.showProjectorsSortedByPriceAsc().forEach(System.out::println);

        System.out.println("\nПроекторы по цене (убывание):");
        task4.showProjectorsSortedByPriceDesc().forEach(System.out::println);

        System.out.println("\nПроекторы по году (возрастание):");
        task4.showProjectorsSortedByYearAsc().forEach(System.out::println);

        System.out.println("\nПроекторы по году (убывание):");
        task4.showProjectorsSortedByYearDesc().forEach(System.out::println);
    }
}