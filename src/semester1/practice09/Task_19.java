package semester1.practice09;

public class Task_19 {

    public static class BookItem {
        private final String title;
        private final String author;
        private final int pages;

        public BookItem(String title, String author, int pages) {
            this.title = title;
            this.author = author;
            this.pages = Math.max(0, pages);
        }

        public int getPages() {
            return pages;
        }

        @Override
        public String toString() {
            return "\"" + title + "\" by " +
                    author + " (" + pages + " pages)";
        }
    }

    public static class Bookshelf {
        private final String genre;
        private final BookItem[] books;
        private int bookCount;

        public Bookshelf(String genre, int capacity) {
            this.genre = genre;
            this.books = new BookItem[Math.max(0, capacity)];
            this.bookCount = 0;
        }

        public boolean putBook(BookItem book) {
            if (book == null || bookCount >= books.length) {
                return false;
            }

            books[bookCount] = book;
            bookCount++;

            return true;
        }

        public BookItem findLongestBook() {
            if (bookCount == 0) {
                return null;
            }

            BookItem longest = books[0];

            for (int i = 1; i < bookCount; i++) {
                if (books[i].getPages() > longest.getPages()) {
                    longest = books[i];
                }
            }

            return longest;
        }

        public int getTotalPagesOnShelf() {
            int total = 0;

            for (int i = 0; i < bookCount; i++) {
                total += books[i].getPages();
            }

            return total;
        }

        @Override
        public String toString() {
            StringBuilder result = new StringBuilder();

            result.append("Bookshelf genre: ")
                    .append(genre).append("\n");

            for (int i = 0; i < bookCount; i++) {
                result.append(i + 1).append(". ")
                        .append(books[i]).append("\n");
            }

            result.append("Total pages: ")
                    .append(getTotalPagesOnShelf());

            return result.toString();
        }
    }

    public static void main(String[] args) {

        Bookshelf bookshelf = new Bookshelf("Fantasy", 5);

        BookItem book1 = new BookItem(
                "Harry Potter", "J.K. Rowling", 350
        );

        BookItem book2 = new BookItem(
                "The Hobbit", "J.R.R. Tolkien", 310
        );

        BookItem book3 = new BookItem(
                "The Lord of the Rings", "J.R.R. Tolkien", 500
        );

        bookshelf.putBook(book1);
        bookshelf.putBook(book2);
        bookshelf.putBook(book3);

        System.out.println(bookshelf);

        System.out.println("\nLongest book:");
        System.out.println(bookshelf.findLongestBook());

        System.out.println("\nTotal pages on shelf:");
        System.out.println(bookshelf.getTotalPagesOnShelf());
    }
}
