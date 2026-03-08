import java.io.*;
import java.util.*;

public class FileNotFoundExceptionCase {
    public static void main(String[] args) {
        try {
            File reader = new File("./DoesNotExist.txt");
            Scanner in = new Scanner(reader);
            System.out.println("After file parser");

            in.close(); 
        }
        catch (FileNotFoundException e) {
            System.err.println("Error: File not found.");
        }
        finally {
            System.out.println("Final block of try..catch");
        }
       
    }
}
