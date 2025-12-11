import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static String FILENAME = "catalog.csv";
    static int BOOKID = 0;
    static int MOVIEID = 0;
    static int ALBUMID = 0;

    public static void createCSVFile(){
        try{
            File catalog = new File(FILENAME);    //Makes file object
            if(catalog.createNewFile()){
                System.out.println("FILE CREATED");
            }else {System.out.println("Imported Catalog From File");}

        }catch(IOException e){
            System.out.println("ERROR");
        }
    }

    //makes bin file
    public static void createBinFile(){
        String binFileName = "catalog.bin";
        try{
            File catalog = new File(binFileName);    //Makes file object
            if(catalog.createNewFile()){
                System.out.println("Bin File Created");
            }else {System.out.println("File Exists");}

        }catch(IOException e){
            System.out.println("ERROR");
        }
    }


    public static void writeToCSV(ArrayList<MediaItem> objList){
        try(FileWriter writer = new FileWriter(FILENAME)){
            //Write CSV Header
            writer.append("Catalog Items:\n");

            for(MediaItem item : objList){
                writer.append(item.toCSV()).append("\n");
            }
            System.out.println("File Saved As: catalog.csv");
        }catch (IOException e){
            System.out.println("Error Writing to CSV File.");
        }
    }

    //Write Data to BIN File
    public static void writeToBin(ArrayList<MediaItem> objList){
        String fileName = "catalog.bin";
        try{FileOutputStream file = new FileOutputStream(fileName);
            DataOutputStream out = new DataOutputStream(file);
            for (MediaItem item: objList) {
                String text = item.toCSV();
                out.writeChars(text);

            }
            out.close();
            file.close();
            System.out.println("Data Saved As: catalog.bin");
        }catch(IOException e){
            System.out.println("IOException Caught In Write To Catalog.bin");
        }
    }

    //Read Data From Bin file
    public static void readFromBin(ArrayList<MediaItem> objList){
        try {
            FileInputStream file = new FileInputStream("catalog.bin");
            DataInputStream in = new DataInputStream(file);
             String newIn = in.readLine();
            in.close();
            file.close();
            System.out.println("Bin File Read:");
            System.out.print(newIn);

        } catch (IOException e) {
            System.out.println("IO Exception Caught in read from bin file.");
        }
    }

    //Read Data from CSV File
    public static ArrayList<MediaItem> readCSV(ArrayList<MediaItem> objList) {
        try(BufferedReader reader = new BufferedReader(new FileReader(FILENAME))){
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null){
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                String[] fields = line.split(",", -1); // -1 keeps empty strings


                int curId = 0;
                String type =fields[0];
                String title = fields[1];
                String creator = fields[2];
                int year = Integer.parseInt(fields[3]);
                int count = Integer.parseInt(fields[4]);

                switch(type){
                    case "Book":
                        BOOKID++;
                        curId = BOOKID;
                        Book book = new Book(curId);
                        book.setTitle(title);
                        book.setAuthor(creator);
                        book.setYear(year);
                        book.setLength(count);
                        objList.add(book);
                        break;

                    case "Movie":
                        MOVIEID++;
                        curId = MOVIEID;
                        Movie movie = new Movie(curId);
                        movie.setTitle(title);
                        movie.setDirector(creator);
                        movie.setYear(year);
                        movie.setLength(count);
                        objList.add(movie);
                        break;

                    case "Album":
                        ALBUMID++;
                        curId = ALBUMID;
                        Album album = new Album(curId);
                        album.setTitle(title);
                        album.setArtist(creator);
                        album.setYear(year);
                        album.setTrackCount(count);
                        objList.add(album);
                        break;
                }
                }
            } catch (IOException e) {
            System.out.println("IO ERROR");
        }
        return objList;
    }

    //Get String input
    public static String getString(){
        String text;
        try{
            Scanner inObject = new Scanner(System.in);
            System.out.print("\t");
            text = inObject.nextLine();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return text;
    }

    //Get Number input
    public static int getNum(){
        int num = 0;
        boolean inLoop = false;
        while (!inLoop) {
            try {
                Scanner inObject = new Scanner(System.in);
                System.out.print("\t");
                num = Integer.parseInt(inObject.nextLine());
                inLoop=true;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            } catch (Exception e) {
                System.out.print("Invalid Entry, try again: ");
            }
        }
        return num;
    }

    //Get true or false response to y/n
    public static boolean getYN(){
        String text;
        Boolean answer= null;
        try{
            while(answer == null) {
                Scanner inObject = new Scanner(System.in);
                System.out.print("\t");
                text = inObject.nextLine();
                if (text.equalsIgnoreCase("n") || text.equalsIgnoreCase("no")) {
                    answer = false;
                }
                if (text.equalsIgnoreCase("y") || text.equalsIgnoreCase("yes")) {
                    answer = true;
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        return answer;
    }

    //gets user input
    //validates input against item options
    public static String getItemType(){
        boolean checked=false;
        String item ="";

        while(!checked) {
            item = getString();
            if (item.equalsIgnoreCase("book")
                    || item.equalsIgnoreCase("movie")
                    || item.equalsIgnoreCase("album")) {
                checked = true;
            } else {
                System.out.println("Please enter one: Book, Movie, Album");
            }
        }
        return item;
    }

    //Get User Input for Book object
    public static void getInfo(Book book){
        System.out.println("Please enter Book information\n");

        System.out.print("Title:");
        String text = getString();
        book.setTitle(text);

        System.out.print("\nAuthor:");
        text = getString();
        book.setAuthor(text);

        System.out.print("\nYear Released:");
        int num = getNum();
        book.setYear(num);

        System.out.print("\nPages:");
        num = getNum();
        book.setLength(num);
    }

    //Get user input for Movie object
    public static void getInfo(Movie movie){
        System.out.println("Please enter Movie information \n");
        System.out.print("Title:");
        String text = getString();
        movie.setTitle(text);

        System.out.print("\nDirector:");
        text = getString();
        movie.setDirector(text);

        System.out.print("\nYear Released:");
        int num = getNum();
        movie.setYear(num);

        System.out.print("\nRuntime (Minutes):");
        num = getNum();
        movie.setLength(num);
    }

    //Get User input for Album Object
    public static void getInfo(Album album){
        System.out.println("Please enter Album information\n");

        System.out.print("Title:");
        String text = getString();
        album.setTitle(text);

        System.out.print("\nArtist:");
        text = getString();
        album.setArtist(text);

        System.out.print("\nYear Released:");
        int num = getNum();
        album.setYear(num);

        System.out.print("\nTrack Count:");
        num = getNum();
        album.setTrackCount(num);
    }

    //Display menu and return menu selection
    public static int menuSelection(){
        String menu = """
                Menu:\s
                
                1) List All\
                
                2) Add Item (Book, Movie, Album)\
                
                3) Save File\
                
                4) Export File (to .bin)\
                
                5) Exit
                
                """;
        int selection = 0;

        System.out.println(menu);
        System.out.print("Selection: ");
        selection = getNum();
        while (selection <= 0 || selection > 5){
            System.out.println("Please enter number from menu.");
            selection = getNum();
        }
        return selection;
    }


    public static void main(String[] args) {

        //List for MediaItems
        ArrayList<MediaItem> objList = new ArrayList<MediaItem>();

        //Check to see if CSV File Exists
        createCSVFile();    //File exists

        //import from CSV file
        readCSV(objList);

        //start menu selection process
        int menuNum = menuSelection();
        System.out.println(menuNum);
        while (menuNum !=5){

            //Display Object Summary
            if (menuNum == 1){
                //Iterate through each MediaItem in the objList
                    // Display .summary() for each item in list
                System.out.println("\t-- Media Items --\n");
                for (MediaItem mediaItem : objList) {
                    System.out.println();
                    mediaItem.summary();
                    System.out.println("----------------");
                }
            }

            //Add New Item
            if (menuNum == 2){

                int curId;
                String itemType;
                boolean itemLoop = true;

                while(itemLoop){
                    System.out.println("\t--- Item Creator ---\n");

                    //Ask what kind of item
                    System.out.print("Enter Item Type: ");
                    itemType = getItemType();

                    //create object based on kind of item
                    if(itemType.equalsIgnoreCase("book")){
                        BOOKID++;
                        curId = BOOKID;
                        Book book = new Book(curId);
                        getInfo(book);
                        objList.add(book);
                        book.summary();
                    }

                    if(itemType.equalsIgnoreCase("movie")){
                        MOVIEID++;
                        curId = MOVIEID;
                        Movie movie = new Movie(curId);
                        getInfo(movie);
                        objList.add(movie);
                        movie.summary();
                    }

                    if(itemType.equalsIgnoreCase("album")){
                        ALBUMID++;
                        curId = ALBUMID;
                        Album album = new Album(curId);
                        getInfo(album);
                        objList.add(album);
                        album.summary();
                    }

                    System.out.println("Add Another Item? y/n");
                    itemLoop = getYN();
                }
            }

            if (menuNum == 3){
                //Save File
                System.out.println("\t--- Saving File ---\n");
                writeToCSV(objList);
                System.out.println("\t --- File Saved ---");
            }

            if (menuNum == 4){
                //Export File
                System.out.println("\t--- Exporting to Binary File ---\n");
                writeToBin(objList);
                System.out.println("\t    --- File Exported ---");
            }

            System.out.println("\n\t---------  ---------\nMake Another Selection? y/n: ");
            boolean check = getYN();
            if (check){
                menuNum = menuSelection();
            }if (!check){
                menuNum = 5;
            }
        }

        System.out.println("--------- Goodbye ---------");

    }
}