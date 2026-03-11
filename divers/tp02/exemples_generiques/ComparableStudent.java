package tp02.exemples_generiques;

public class ComparableStudent implements Comparable<ComparableStudent> {
    private final String name;
    private final int age;

    public ComparableStudent(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /* Parent's method we need to override. */
    @Override
    public int compareTo(ComparableStudent otherStudent) {
        if (this.equals(otherStudent)) {
            return 0;
        }
        int nameDiff = name.compareToIgnoreCase(otherStudent.name);
        if (nameDiff != 0) {
            return nameDiff;
        }
        return age - otherStudent.age;
    }

    /* Parent's method we need to override. */
    @Override
    public boolean equals(Object otherStudent) {
        if (this == otherStudent)
            return true;
        if (otherStudent == null)
            return false;
        if (getClass() != otherStudent.getClass())
            return false;

        ComparableStudent other = (ComparableStudent) otherStudent;
        /* We compare names */
        int nameDiff = name.compareToIgnoreCase(other.name);
        if (nameDiff != 0) {
            return false;
        }
        /* Names are the same, so we compare ages */
        return age - other.age  == 0;
    }

    @Override
    public int hashCode() {
        return name.hashCode() + age;
    }

}
