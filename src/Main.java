import Task2.ArrayMapper;
import Task2.Function;
import TaskOne.UndoStringBuilder;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

//        //Для задачи первой
//        UndoStringBuilder sb = new UndoStringBuilder("Hello");
//
//        sb.append(" World");
//        System.out.println(sb);
//
//        sb.insert(5, ",");
//        System.out.println(sb);
//
//        sb.replace(7, 12, "Java");
//        System.out.println(sb);
//
//        sb.undo();
//        System.out.println(sb);
//
//        sb.undo();
//        System.out.println(sb);

        //Для задачи второй
        // Целые числа
        Integer[] numbers = {1, 2, 3, 4, 5};

        Function<Integer> multiplyByTwo = n -> n * 2;

        Integer[] result = ArrayMapper.arrayMapping(numbers, multiplyByTwo);

        System.out.println(Arrays.toString(result)); // [2, 4, 6, 8, 10]
    }
}