public class GarbageTest {
    private String name;

    public GarbageTest(String name) {
        this.name = name;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Объект " + name + " уничтожен сборщиком мусора.");
        super.finalize();
    }
}