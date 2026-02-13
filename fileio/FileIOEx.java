package fileio;

import java.io.File;
import java.util.Scanner;

public class FileIOEx {
    public static void main(String[] args) throws Exception {
        
        //give the path of the file
        File f = new File("C:\\Users\\yanez\\Documents\\GitHub\\Object-Oriented-Programming\\fileio\\test.txt");

        //scans the file to read
        Scanner scan = new Scanner(f);

        //prints out first line of the file
        System.out.println(scan.next());
    }
}
