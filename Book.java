public class Book 
{
    private String title;
    private String author;
    private String isbn;
    private boolean available;

    public Book(String title, String author, String isbn)
    {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
    }

    public String getTitle()
    {
        return title;
    }

    public String getauthor()
    {
        return author;
    }

    public String getisbn()
    {
        return isbn;
    }

    public boolean getavailable()
    {
        return available;
    }
}
