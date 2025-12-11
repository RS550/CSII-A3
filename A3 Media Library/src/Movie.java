import java.lang.Override;
import java.lang.String;

public class Movie extends MediaItem{
    //fields
    public int movieId = 0;
    public String title;
    protected String director;
    protected int year;
    protected int runTime;

    //Constructors
    public Movie(int id){
        super(id);
        this.id = id;
    }

    //Setters
    public void setTitle(String title){this.title = title;}

    public void setDirector(String text){
        this.director = text;
    }

    public void setYear(int year){
        this.year = year;
    }

    public void setLength(int time){
        this.runTime = time;
    }

    //Getters
    public int getId(){return movieId;}
    public String getTitle(){return title;}
    public String getCreator(){return director;}
    public int getYear(){return year;}
    public int getCount(){return runTime;}
    public String getType(){return "Movie";}

    //Override writing to CSV file
    @Override
    public String toCSV(){
        String saveAs = "Movie"+","+this.title+","+this.director+","+this.year+","+this.runTime;
        return saveAs;
    }

    //Override to display the object info
    @Override
    public void summary(){
        System.out.println("Movie Summary:\nId: "+
                id+"\nTitle: "+title+"\nDirector: "+director+"\nYear: "+year+"\nRuntime: "+runTime);
    }
}

