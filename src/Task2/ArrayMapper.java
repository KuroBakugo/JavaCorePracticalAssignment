package Task2;

import java.lang.reflect.Array;

public class ArrayMapper {

    @SuppressWarnings("unchecked")
    public static <T> T[] arrayMapping(T[] array, Function<T> function) {
        if (array == null || function == null) {
            throw new IllegalArgumentException("Arguments cannot be null");
        }

        T[] result = (T[]) Array.newInstance(array.getClass().getComponentType(), array.length);

        for (int i = 0; i < array.length; i++) {
            result[i] = function.apply(array[i]);
        }

        return result;
    }
}
