package cars;

public class Car implements Movable {
    private String brand;
    private int year;
    private int mileage;

    public Car(String brand, int year, int mileage) {
        this.brand = brand;
        setYear(year);
        this.mileage = mileage;
    }

    public String getBrand() {
        return brand;
    }

    public int getYear() {
        return year;
    }

    public int getMileage() {
        return mileage;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setYear(int year) {
        if (year >= 1900) {
            this.year = year;
        } else {
            System.out.println("Ошибка: год не может быть меньше 1900!");
        }
    }

    public void setMileage(int mileage) {
        if (mileage >= 0) {
            this.mileage = mileage;
        } else {
            System.out.println("Ошибка: пробег не может быть отрицательным!");
        }
    }

    public void drive(int km) {
        if (km > 0) {
            mileage += km;
            System.out.println(brand + " проехала " + km + " км. Новый пробег: " + mileage);
        } else {
            System.out.println("Некорректное значение километров!");
        }
    }

    @Override
    public void move(int distance) {
        mileage += distance;
        System.out.println(brand + " проехала " + distance + " км. Пробег теперь: " + mileage);
    }
}