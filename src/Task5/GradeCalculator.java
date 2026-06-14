package Task5;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GradeCalculator {
    public Map<String, Double> calculateAverageGrades(List<Student> students) {
        return students.parallelStream() // Parallel Stream для параллельной обработки
                .flatMap(student -> student.getGrades().entrySet().stream())
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey, // группируем по предмету
                        Collectors.averagingDouble(Map.Entry::getValue) // средняя оценка
                ));
    }

}
