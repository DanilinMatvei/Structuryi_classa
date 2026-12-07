
public class Main {
    public static void main(String[] args) {
        Author tolkien = new Author("John", "Tolkien", 9);
        Book lotr = new Book("The Lord of the Rings", 1954, tolkien, 1178);

        Author chekhov = new Author("Anton", "Chekhov", 4);
        Book story = new Book("The Lady with the Dog", 1899, chekhov, 60);

        System.out.println(lotr.isBig());            // true
        System.out.println(story.isBig());           // false

        System.out.println(lotr.matches("Tolkien")); // true
        System.out.println(lotr.matches("John"));    // true
        System.out.println(lotr.matches("Lord"));    // true
        System.out.println(lotr.matches("Rowling")); // false

        System.out.println(lotr.estimatePrice());    // 3 * 1178 * 3 = 10602
        System.out.println(story.estimatePrice());   // max(250, 3*60*2=360) = 360

        Author lowRating = new Author("Anon", "Unknown", 1);
        Book brochure = new Book("Brochure", 2024, lowRating, 10);
        System.out.println(brochure.estimatePrice()); // max(250, 3*10*1=30) = 250
    }
}