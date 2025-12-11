import java.lang.Override;
import java.lang.String;

public class Album extends MediaItem{
    //fields
    public int albumId = 0;
    public String title;
    protected String artist;
    protected int year;
    protected int trackCount;

    //Constructors
    public Album(int id){
        super(id);
        this.id = id;
    }

    //Setters
    public void setTitle(String title){this.title = title;}

    public void setArtist(String text){
        this.artist = text;
    }

    public void setYear(int year){
        this.year = year;
    }

    public void setTrackCount(int count){
        this.trackCount = count;
    }

    //Getters
    public int getId(){return albumId;}
    public String getTitle(){return title;}
    public String getCreator(){return artist;}
    public int getYear(){return year;}
    public int getCount(){return trackCount;}
    public String getType(){return "Album";}

    //Override writing to CSV file
    @Override
    public String toCSV(){
        String saveAs = "Album"+","+this.title+","+this.artist+","+this.year+","+this.trackCount;
        return saveAs;
    }

    //Override to display object info
    @Override
    public void summary(){
        System.out.println("Album Summary: \nId: "+
                id+"\nTitle: "+title+"\nArist: "+artist+"\nYear: "+year+"\nTrack Count: "+trackCount);
    }
}
