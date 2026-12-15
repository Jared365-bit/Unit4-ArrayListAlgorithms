import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.*;

public class FileOperator {
    private static File myFile;
    private static Scanner fileReader;

    public ArrayList<String> getStringData(String filename) {
        ArrayList<String> list = new ArrayList<>(); 
        try{
            myFile = new File(fileName);
            FileReader = new Scanner(myFile);
        
        
            while(fileReader.hasNextLine()){
                list.add(fileReader.nextLine());
        }
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        return list;
    }
}
