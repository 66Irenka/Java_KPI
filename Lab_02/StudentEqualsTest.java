import nl.jqno.equalsverifier.EqualsVerifier;

public class StudentEqualsTest {

    public static void main(String[] args) {

        EqualsVerifier.forClass(Student.class)
                .verify();

        System.out.println("EqualsVerifier: PASSED");
        System.out.println("equals() and hashCode() contract verified.");
    }
}