package tp02.exemples_generiques;

import java.util.*;

public class IntegerList {
        private List<Integer> values;

        public IntegerList() {
            values = new ArrayList<>();
        }

        public void add(Integer value) {
            values.add(value);
        }

        public Integer[] getValuesAsArray() {
            Integer[] result = new Integer[values.size()];
            result = values.toArray(result);
            return result;
        }
}
