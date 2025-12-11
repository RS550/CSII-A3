public abstract class MediaItem{

    //fields
    protected int id;

    //constructor to be passed to subclasses not make mediaItems
    public MediaItem(int id) {
        this.id = id;
    }

    //Override to write to CSV
    public abstract String toCSV();

    //Override in subclasses for object info
    public void summary() {}
}

