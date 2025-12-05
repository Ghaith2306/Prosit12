import java.util.*;


public class Main {
    public static void main(String[] args) {
        StudentManagement sm = new StudentManagement();


        List<Student> list = Arrays.asList(
                new Student(3, "Sami", 22),
                new Student(1, "Ahmed", 20),
                new Student(2, "Mouna", 21)
        );


        System.out.println("--- Affichage des étudiants ---");
        sm.displayStudents(list, System.out::println);


        System.out.println("\n--- Étudiants avec âge > 20 ---");
        sm.displayStudentsByFilter(list, s -> s.getAge() > 20, System.out::println);


        System.out.println("\n--- Noms des étudiants ---");
        System.out.println(sm.returnStudentsNames(list, Student::getNom));
    }
}