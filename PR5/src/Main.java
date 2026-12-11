import java.util.Arrays;
import java.util.List;

public final class Main {
    public static void main(String[] args) {
        Student[] students = {
            new Student(103, "Анна", 88.5),
            new Student(101, "Борис", 92.0),
            new Student(104, "Вера", 92.0),
            new Student(102, "Глеб", 76.0)
        };

        Student[] byId = students.clone();
        StudentSorts.insertionSort(byId);
        System.out.println("1, 4. Вставки по ID (Student implements Comparable):");
        Arrays.stream(byId).forEach(System.out::println);

        Student[] byGpa = students.clone();
        StudentSorts.quickSort(byGpa, new SortingStudentsByGPA());
        System.out.println("\n2. Быстрая сортировка по баллу по убыванию:");
        Arrays.stream(byGpa).forEach(System.out::println);

        List<Student> merged = StudentSorts.mergeStudentLists(
            Arrays.asList(students[0], students[1]),
            Arrays.asList(students[2], students[3]));
        System.out.println("\n3. Объединение списков, сортировка слиянием по ID:");
        merged.forEach(System.out::println);
    }
}
