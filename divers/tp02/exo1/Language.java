package tp02.exo1;

public enum Language {
    ENGLISH("English"),
    FRENCH("French"),
    GERMAN("German"),
    SPANISH("Spanish"),
    ITALIAN("Italian"),
    CHINESE("Chinese"),
    JAPANESE("Japanese"),
    KOREAN("Korean"),
    ARABIC("Arabic"),
    RUSSIAN("Russian"),
    PORTUGUESE("Portuguese"),
    OTHER("Other");

    private final String name;

    Language(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }

}
