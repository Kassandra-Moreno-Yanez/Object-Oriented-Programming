package fileio;

import java.io.BufferedReader;
import java.io.File;
import java.nio.Buffer;
import java.util.Scanner;

public class FileIOEx {
    public static void main(String[] args) throws Exception {
        
        give the path of the file
        File f = new File("C:\\Users\\yanez\\Documents\\GitHub\\Object-Oriented-Programming\\fileio\\test.txt");

        scans the file to read
        Scanner scan = new Scanner(f);

        prints out first line of the file
        System.out.println(scan.next());

        while(scan.hasNext()) {
            System.out.println(scan.next());
        }

        filereader fr = new filereader();
        BufferedReader br = fr.getreader("C:\\Users\\yanez\\Documents\\GitHub\\Object-Oriented-Programming\\fileio\\test.txt");

    }
}
