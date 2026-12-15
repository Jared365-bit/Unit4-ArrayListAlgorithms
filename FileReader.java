import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileReader {
    public static ArrayList<String> getStringData(String filename) {
        ArrayList<String> lines = new ArrayList<String>();
        try {
            Scanner input = new Scanner(new File(filename));
            while (input.hasNextLine()) {
                lines.add(input.nextLine());
            }
            input.close();
        } catch (FileNotFoundException e) {
            System.out.println("Could not find " + filename);
        }
        return lines;
    }
}
