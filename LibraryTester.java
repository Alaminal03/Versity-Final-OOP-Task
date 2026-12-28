public class LibraryTester {
    public static void main(String[] args) {
        Book b1 = new Book();
        System.out.println("1====================");
        b1.bookInfo();
        b1.name = "The Hobbt";
        b1.author = "J.R.R Tolkien";
        b1.pages = 310;


        System.out.println("2====================");
        b1.bookInfo();

        System.out.println("3=====================");

    }
}