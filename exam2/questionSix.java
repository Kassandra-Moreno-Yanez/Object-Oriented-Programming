
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;

public class questionSix {
    public static void main(String[] args) throws Exception {
        // Read the CSV file and calculate the average price
        BufferedReader br = new BufferedReader(new FileReader("produce.csv"));

        String line;
        double total = 0.0;
        int count = 0;

        // Skip the header line
        while ((line = br.readLine()) != null) {
            // Split the line by comma and extract the price
            String[] data = line.split(",");
            double price = Double.parseDouble(data[2]);
            total += price;
            count++;
        }
        br.close();

        // Calculate the average price
        double average = total / count;

        // Write the average price to a new text file
        PrintWriter pw = new PrintWriter(new FileWriter("AvgPrice.txt"));
        pw.println("Average Price: " + average);
        pw.close();
    }
}
