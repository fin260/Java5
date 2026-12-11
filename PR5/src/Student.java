import java.util.Objects;

/** Естественный порядок студентов: по номеру студенческого билета. */
public final class Student implements Comparable<Student> {
    private final int idNumber;
    private final String name;
    private final double gpa;

    public Student(int idNumber, String name, double gpa) {
        if (idNumber < 0 || !Double.isFinite(gpa) || gpa < 0 || gpa > 100) {
            throw new IllegalArgumentException("ID must be nonnegative and GPA must be in [0, 100]");
        }
        this.idNumber = idNumber;
        this.name = Objects.requireNonNull(name, "name");
        this.gpa = gpa;
    }

    public int getIdNumber() { return idNumber; }
    public String getName() { return name; }
    public double getGpa() { return gpa; }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(idNumber, other.idNumber);
    }

    @Override
    public String toString() {
        return String.format("Student{id=%d, name='%s', gpa=%.1f}", idNumber, name, gpa);
    }
}
