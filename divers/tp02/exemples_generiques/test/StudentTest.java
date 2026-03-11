package tp02.exemples_generiques.test;

import org.junit.jupiter.api.Test;
import tp02.exemples_generiques.ComparableStudent;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {
    static ComparableStudent s1 = new ComparableStudent("Albert", 19);
    static ComparableStudent s2 = new ComparableStudent("Albertine", 19);
    static ComparableStudent s3 = new ComparableStudent("Albertine", 20);
    static ComparableStudent s4 = null;

    @Test
    void testHashCode() {
        assertEquals(s1.hashCode(), s1.hashCode());
        assertNotEquals(s1.hashCode(), s2.hashCode());
        assertNotEquals(s2.hashCode(), s3.hashCode());
    }

    @Test
    void testEquals() {
        assertNotEquals(s1, s2);
        assertEquals(s1, s1);
        assertNotEquals(s1, s4);
    }

    @Test
    void compareTo() {
        assertEquals(s1.compareTo(s1), 0);
    }

}