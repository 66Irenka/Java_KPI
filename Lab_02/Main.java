import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class Main {

    public static void main(String[] args) {

        Student original = new Student("Iryna", 35, "IP-zp51", 95.5);

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        System.out.println("Original object:");
        System.out.println(original);

        String json = gson.toJson(original);

        System.out.println("\nSerialized JSON:");
        System.out.println(json);

        Student restored = gson.fromJson(json, Student.class);

        System.out.println("\nDeserialized object:");
        System.out.println(restored);

        System.out.println("\nComparison results:");
        System.out.println("equals(): " + original.equals(restored));
        System.out.println("Same reference: " + (original == restored));
        System.out.println("Equal hash codes: "
                + (original.hashCode() == restored.hashCode()));
    }
}