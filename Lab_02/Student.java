import java.util.Objects;

public final class Student {

    private final String name;
    private final int age;
    private final String group;
    private final double averageGrade;

    public Student(String name, int age, String group, double averageGrade) {
        this.name = name;
        this.age = age;
        this.group = group;
        this.averageGrade = averageGrade;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Student student = (Student) obj;

        return age == student.age
                && Double.compare(averageGrade, student.averageGrade) == 0
                && Objects.equals(name, student.name)
                && Objects.equals(group, student.group);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, group, averageGrade);
    }

    @Override
    public String toString() {
        return "Student{name='" + name
                + "', age=" + age
                + ", group='" + group
                + "', averageGrade=" + averageGrade + "}";
    }
}