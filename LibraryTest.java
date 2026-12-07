public class LibraryTest
 {
 
    public static void main(String[] args) 
    {
 
        Library library = new Library();
 
        library.displayBooks();
 
        Member member = new Member("Alice", "M001");
 
        library.registerMember(member);
 
        Book book = library.getBook(0);
 
    }
}