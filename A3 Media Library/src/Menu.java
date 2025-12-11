import java.io.*;
import java.util.Scanner;

public class Menu{
    int idCount = 0;
    int bookCount = 0;
    int movieCount = 0;
    int albumCount = 0;

    String menu = "Menu Options:\n" +
            "1) List All"+
            "2) Add Item"+
            "3) Save File"+
            "4) Export File"+
            "5) Exit";

    public void displaySummary(MediaItem mediaItem){
        mediaItem.summary();
    }

    //Get Number input
    public int getNum(){
        int num = 0;
        try {
            Scanner inObject = new Scanner(System.in);
            System.out.println("Enter Menu Selection: ");
            num = Integer.parseInt(inObject.nextLine());
        } catch (Exception e) {
            System.out.println("Please enter menu number. ");
        }
        return num;
    }

    public int selectionValidation(int selection){
        if(selection < 0 || selection > 5){
            System.out.println("Please enter a menu option.");
            selection = getNum();
        }
        return selection;
    }

    //Get String input
    public String getString(){
        String text;
        try{
            Scanner inObject = new Scanner(System.in);
            System.out.print(": ");
            text = inObject.nextLine();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        //Input statement here
        return text;
    }

    public int idCount(){
        idCount++;
        return idCount;
    }

    public MediaItem addItem() {
        String itemType;
        System.out.println("Item Entry:");
        //Ask what kind of item
        System.out.println("\tEnter Item Type: ");
        itemType = getString();
        System.out.println(itemType);

        //Get title
        System.out.println("\tEnter Title: ");
        String title = getString();
        System.out.println(title);

        //generate id
        int curId = idCount();
        System.out.println("Cur id = " + curId);

        //create object based on kind of item


        //get setter information
        //set setter constructors

        //return object
        return null;
    }
}
