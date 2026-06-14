import Task5.GradeCalculator;
import Task5.Student;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {

        List<Student> students = Arrays.asList(
                new Student("Student1", Map.of("Math", 90, "Physics", 85)),
                new Student("Student2", Map.of("Math", 95, "Physics", 88)),
                new Student("Student3", Map.of("Math", 88, "Chemistry", 92)),
                new Student("Student4", Map.of("Physics", 78, "Chemistry", 85))
        );

        GradeCalculator calculator = new GradeCalculator();
        Map<String, Double> averageGrades = calculator.calculateAverageGrades(students);

        System.out.println("=== Средние оценки по предметам ===\n");
        averageGrades.forEach((subject, avgGrade) ->
                System.out.printf("%s: %.2f%n", subject, avgGrade)
        );
    }
}