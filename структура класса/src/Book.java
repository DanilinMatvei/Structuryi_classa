
public class Book {
    private final String title;
    private final int releaseYear;
    private final Author author;
    private final int pages;

    public Book(String title, int releaseYear, Author author, int pages) {
        this.title = title;
        this.releaseYear = releaseYear;
        this.author = author;
        this.pages = pages;
    }

    public boolean isBig() {
        return pages > 500;
    }

    public boolean matches(String word) {
        return title.contains(word)
                || author.getName().contains(word)
                || author.getSurname().contains(word);
    }

    public int estimatePrice() {
        int price = (int) Math.floor(3 * pages * Math.sqrt(author.getRating()));
        return Math.max(250, price);
    }
}