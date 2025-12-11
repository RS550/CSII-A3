import java.lang.Override;
import java.lang.String;

public class Book extends MediaItem{
    //fields
    public int bookId = 0;
    protected String author;
    protected int year;
    protected int pageCount;
    protected String title;

    //Constructors
    public Book(int id){
        super(id);
        this.id = id;
    }

    //Setters
    public void setTitle(String title){this.title = title;}

    public void setAuthor(String text){
        this.author = text;
    }

    public void setYear(int year){
        this.year = year;
    }

    public void setLength(int count){
        this.pageCount = count;
    }

    //Getters
    public int getId(){return bookId;}
    public String getTitle(){return title;}
    public String getCreator(){return author;}
    public int getYear(){return year;}
    public int getCount(){return pageCount;}
    public String getType(){return "Book";}

    //Override writing to CSV file
    @Override
    public String toCSV(){
        String saveAs = "Book"+","+this.title+","+this.author+","+this.year+","+this.pageCount;
        return saveAs;
    }

    //Override to display object info
    @Override
    public void summary(){
        System.out.println("Book Summary:\nId: "+
                id+"\nTitle: "+title+"\nAuthor: "+author+ "\nYear: "+year+"\nPage Count: "+pageCount);
    }

}
