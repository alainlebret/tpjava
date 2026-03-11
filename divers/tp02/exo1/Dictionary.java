package tp02.exo1;

import java.util.Objects;

/**
 * A class that defines a dictionary object that is also a document.
 *
 * @author Alain Lebret
 * @version 0.2.0
 */
public class Dictionary extends Document {
    private final Language language;

    public Dictionary(int number, String title, Language language) {
        super(number, title);
        this.language = language;
    }

    public Dictionary(Dictionary dic) {
        super(dic);
        language = dic.language;
    }

    public Language getLanguage() {
        return language;
    }

    /**
     * Tests if this dictionary is equal to the given one.
     *
     * @param o The book to test with.
     * @return true if both books are equal, false otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Dictionary)) {
            return false;
        }
        if (!super.equals(o)) {
            return false;
        }
        Dictionary d = (Dictionary) o;
        return super.equals(o) && Objects.equals(language, d.language);
    }

    @Override
    public int hashCode() {
        int hashcode = super.hashCode();
        hashcode = 31 * hashcode + language.hashCode();
        return hashcode;
    }

    /**
     * Returns the string representation of this dictionary. The returned
     * string has the following format:
     * {@code [XXXXXX]. "title". (language).}, where {@code XXXXXX}
     * is the number of the document.
     * Each of the capital letters represents a single decimal digit.
     * If the number of this document is too small to fill up its field, the
     * field is padded with leading zeros.
     */
    @Override
    public String toString() {
        return super.toString() + String.format(" (%s)", getLanguage());
    }

}
