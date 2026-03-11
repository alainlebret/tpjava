package tp02.exemples_generiques;

import java.util.ArrayList;
import java.util.List;

public class AnyTypeList<T> {
    private List<T> values;

    public AnyTypeList() {
        values = new ArrayList<>();
    }

    public void add(T value) {
        values.add(value);
    }

    public T[] getValuesAsArray() {
        T[] result = (T[]) new Object[values.size()];
        result = values.toArray(result);
        return result;
    }

}
