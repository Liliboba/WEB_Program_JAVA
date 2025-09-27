import Bank.BankAccount;
import Bank.SavingAccount;
import Shapes.Circle;
import Shapes.Rectangle;
import Shapes.Shape;
import cars.Bicycle;
import cars.Car;
import cars.ElectricCar;
import cars.Movable;

import java.util.Random;

public class Main {
    public static void main(String[] args) {

        //1. Примитивы и объекты
//•	Объявите переменные всех 8 примитивных типов и присвойте им значения.
//•	Создайте объект класса String и объект любого собственного класса.
//•	Выведите все значения на экран.

        String name;
        boolean and;
        char st;
        int number1;
        double number2;
        float number3;
        long number4;
        byte number5;

        System.out.println("Новое задание");

//        2. Операторы
//•	Напишите программу, которая принимает два числа int a и int b.
//•	Выведите результаты: a+b, a-b, a*b, a/b, a%b.
//•	Проверьте:
//        o	a > b
//        o	a == b
//        o	делится ли a на b без остатка.

        int a = 2;
        int b = 3;

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));

        if (b != 0) {
            System.out.println("a / b = " + (a / b));
            System.out.println("a % b = " + (a % b));
        } else {
            System.out.println("a / b = Деление на ноль невозможно");
            System.out.println("a % b = Деление на ноль невозможно");
        }

        System.out.println("a > b ? " + (a > b));
        System.out.println("a == b ? " + (a == b));
        if (b != 0) {
            System.out.println("a делится на b без остатка? " + (a % b == 0));
        } else {
            System.out.println("a делится на b без остатка? невозможно (b = 0)");
        }

        System.out.println("Новое задание");

//        3. Класс cars.Car
//•	Создайте класс cars.Car с полями: brand (марка), year (год выпуска), mileage (пробег).
//•	Добавьте конструктор и метод drive(int km), который увеличивает пробег.
//•	В main создайте два объекта и вызовите drive().
//        4. Инкапсуляция
//•	Сделайте все поля класса cars.Car private.
//•	Добавьте геттеры и сеттеры.
//•	В сеттере для year запретите устанавливать значения меньше 1900.
//•	Проверьте работу в main.

        Car car1 = new Car("Toyota", 2015, 120000);
        Car car2 = new Car("BMW", 2018, 80000);

        System.out.println("Марка: " + car1.getBrand());
        System.out.println("Год: " + car1.getYear());
        System.out.println("Пробег: " + car1.getMileage());
        car1.setYear(1890);
        car1.setYear(2020);
        System.out.println("Новый год: " + car1.getYear());

        car1.setMileage(-500); // Ошибка
        car1.setMileage(130000); // Успешно
        System.out.println("Новый пробег: " + car1.getMileage());

        car1.drive(300);

        System.out.println("Новое задание");

//        5. Наследование
//•	Создайте класс cars.ElectricCar, который наследуется от cars.Car.
//•	Добавьте поле batteryLevel.
//•	Реализуйте метод charge(), который увеличивает заряд батареи.
//•	В main создайте cars.ElectricCar и вызовите его методы.

        ElectricCar tesla = new ElectricCar("Tesla Model 3", 2022, 15000, 60);

        tesla.drive(120);
        tesla.charge(30);
        tesla.charge(20);

        System.out.println("Итоговый заряд батареи: " + tesla.getBatteryLevel() + "%");

        System.out.println("Новое задание");

//        6. Полиморфизм
//•	Создайте абстрактный класс Shape с методом double area().
//•	Создайте классы Circle и Rectangle, которые переопределяют метод area().
//•	В main создайте массив Shape[], заполните разными фигурами и выведите площади.


        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle(5);
        shapes[1] = new Rectangle(4, 6);
        shapes[2] = new Circle(2.5);

        for (int i = 0; i < shapes.length; i++) {
            System.out.println("Фигура " + (i+1) + ": площадь = " + shapes[i].area());
        }

        System.out.println("Новое задание");

//        7. Интерфейс
//•	Создайте интерфейс Movable с методом move(int distance).
//•	Реализуйте его в классах Car и Bicycle.
//•	В main вызовите move() для разных объектов.

        Movable car = new Car("Toyota", 2015, 100);
        Movable bike = new Bicycle("MountainBike", 200);

        // Вызываем метод move()
        car.move(150);
        bike.move(25);

        // Полиморфизм через интерфейс
        Movable[] transport = {car, bike};
        for (Movable m : transport) {
            m.move(10); // каждый объект движется по-своему
        }

        System.out.println("Новое задание");

//        8. Массивы и циклы
//•	Создайте массив int на 10 элементов.
//•	Заполните случайными числами от 0 до 100.
//•	Найдите минимальное, максимальное и среднее значение.

        int[] numbers = new int[10];
        Random rand = new Random();

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = rand.nextInt(101);
        }

        System.out.print("Массив: ");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();

        // Находим минимальное, максимальное и сумму
        int min = numbers[0];
        int max = numbers[0];
        int sum = 0;

        for (int num : numbers) {
            if (num < min) min = num;
            if (num > max) max = num;
            sum += num;
        }

        double average = (double) sum / numbers.length;

        // Вывод результатов
        System.out.println("Минимальное: " + min);
        System.out.println("Максимальное: " + max);
        System.out.println("Среднее: " + average);

        System.out.println("Новое задание");

//        9. JVM и объекты
//•	Напишите класс GarbageTest, где создаётся много строк (String).
//•	Переопределите метод finalize() и выведите сообщение при уничтожении объекта.
//•	Вызовите System.gc() и посмотрите результат.

        for (int i = 0; i < 100; i++) {
            new GarbageTest("Object-" + i);
        }

        System.out.println("Запрос на сборку мусора...");
        System.gc();

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Программа завершена.");

//        10. Мини-проект «Банк»
//•	Создайте класс BankAccount с полем balance (private) и методами: deposit(), withdraw(), getBalance().
//•	Создайте класс SavingAccount, наследник BankAccount, который добавляет метод addInterest().
//•	Создайте интерфейс Printable с методом printInfo(). Реализуйте его в обоих классах.
//•	В main создайте массив счетов (BankAccount[]) и выведите информацию о каждом


        BankAccount acc1 = new BankAccount(1000);
        SavingAccount acc2 = new SavingAccount(2000, 5);

        acc1.deposit(500);
        acc1.withdraw(200);

        acc2.deposit(300);
        acc2.addInterest();

        BankAccount[] accounts = {acc1, acc2};

        System.out.println("\nИнформация о счетах:");
        for (BankAccount acc : accounts) {
            acc.printInfo();
        }
    }
}