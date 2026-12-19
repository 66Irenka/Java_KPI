import com.google.gson.Gson;

public class MainTest {

    private static int passed = 0;
    private static int total = 0;

    private static void test(String name, boolean condition) {
        total++;

        if (condition) {
            passed++;
        }

        System.out.println(name + ": "
                + (condition ? "PASSED" : "FAILED"));
    }

    public static void main(String[] args) {

        Student first = new Student("Iryna", 35, "IP-zp51", 95.5);
        Student second = new Student("Iryna", 35, "IP-zp51", 95.5);

        test("Test 1: Reflexivity", first.equals(first));

        test("Test 2: Equal objects", first.equals(second));

        test("Test 3: Symmetry",
                first.equals(second) && second.equals(first));

        Student third = new Student("Iryna", 35, "IP-zp51", 95.5);

        test("Test 4: Transitivity",
                first.equals(second)
                && second.equals(third)
                && first.equals(third));

        test("Test 5: Different name",
                !first.equals(new Student("Anna", 35, "IP-zp51", 95.5)));

        test("Test 6: Different age",
                !first.equals(new Student("Iryna", 25, "IP-zp51", 95.5)));

        test("Test 7: Different group",
                !first.equals(new Student("Iryna", 35, "IP-zp52", 95.5)));

        test("Test 8: Different grade",
                !first.equals(new Student("Iryna", 35, "IP-zp51", 90.0)));

        test("Test 9: Null comparison", !first.equals(null));

        test("Test 10: Different object type", !first.equals("Iryna"));

        test("Test 11: Equal hash codes",
                first.hashCode() == second.hashCode());

        Gson gson = new Gson();
        String json = gson.toJson(first);
        Student restored = gson.fromJson(json, Student.class);

        test("Test 12: JSON serialization and deserialization",
                first.equals(restored) && first != restored);

        System.out.println("------------------------------");
        System.out.println("Passed: " + passed + "/" + total);
    }
}
