package tp02.exo1;

public enum Prize {
    GONCOURT("Goncourt"),
    MEDICIS("Médicis"),
    FEMINA("Femina"),
    INTERALLIE("Interallié"),
    PULITZER("Pulitzer"),
    OTHER("Autre");

    private final String name;

    Prize(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}