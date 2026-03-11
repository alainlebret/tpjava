package tp02.exo1;

/**
 * A class that defines a novel object that is specific book.
 *
 * @author Alain Lebret
 * @version 0.1.0
 */
public class Novel extends Book {
    private final Prize prize;

    public Novel(int number, String title, String author,
                 int numberOfPages, Prize prize) {
        super(number, title, author, numberOfPages);
        this.prize = prize;
    }

    public Novel(Novel novel) {
        super(novel);
        this.prize = novel.prize;
    }

    public Prize getPrize() {
        return prize;
    }

    /**
     * Tests if this novel is equal to the given one.
     *
     * @param o The novel to test with.
     * @return true if both novels are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Novel)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        Novel novel = (Novel) o;
        return prize == novel.prize;
    }

    @Override
    public int hashCode() {
        int result = super.hashCode();
        result = 31 * result + (prize != null ? prize.hashCode() : 0);
        return result;
    }

    @Override
    public String toString() {
        return super.toString() + String.format(". %s", prize);
    }
}
