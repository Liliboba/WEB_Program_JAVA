package cars;

public class ElectricCar extends Car {
    private int batteryLevel;

    public ElectricCar(String brand, int year, int mileage, int batteryLevel) {
        super(brand, year, mileage);
        this.batteryLevel = batteryLevel;
    }

    public void charge(int amount) {
        if (amount > 0) {
            batteryLevel += amount;
            if (batteryLevel > 100) {
                batteryLevel = 100;
            }
            System.out.println("Заряд увеличен на " + amount + "%. Текущий уровень: " + batteryLevel + "%");
        } else {
            System.out.println("Некорректное значение заряда!");
        }
    }

    public int getBatteryLevel() {
        return batteryLevel;
    }
}
