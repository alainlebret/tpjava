package tp02.exo1;

public enum Level {
    COLLEGE("College"),
    HIGH_SCHOOL("High School"),
    UNIVERSITY("University"),
    OTHER("Other");

    private final String name;

    Level(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}
