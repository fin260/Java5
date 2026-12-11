import java.util.Comparator;

/** Убывание итогового балла; при равенстве — возрастание ID. */
public final class SortingStudentsByGPA implements Comparator<Student> {
    @Override
    public int compare(Student a, Student b) {
        int byGpa = Double.compare(b.getGpa(), a.getGpa());
        return byGpa != 0 ? byGpa : Integer.compare(a.getIdNumber(), b.getIdNumber());
    }
}
