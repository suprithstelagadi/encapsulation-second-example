package en;

public class Test {
    public static void main(String[] args) {
        Developer d = new Developer();

        d.write();

        Manager m = new Manager();

        m.manage();

        Tester t = new Tester();
        t.tees();
    }
}
