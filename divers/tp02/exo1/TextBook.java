package tp02.exo1;

public class TextBook extends Book {
    private final Level level;

    public TextBook(int number, String title, String author, int numberOfPages, Level level) {
        super(number, title, author, numberOfPages);
        this.level = level;
    }

    public TextBook(TextBook book) {
        super(book);
        level = book.level;
    }

    public Level getLevel() {
        return level;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TextBook)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        TextBook textBook = (TextBook) o;
        return level == textBook.level;
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + (level != null ? level.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(". %s", level);
    }

}
