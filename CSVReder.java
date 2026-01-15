import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReder {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\filename.txt"));
        try {
            StringBuilder sb = new StringBuilder();
            String line = br.readLine();

            int line_number = 3;
            while (line != null) {
                sb.append(line);
                sb.append(System.lineSeparator());
                line = br.readLine();
                if (!compareCSV(line)) {
                    System.out.println(line_number);
                    System.out.println(line);
                    System.out.println();
                }
                line_number++;
            }
            String everything = sb.toString();
        } finally {
            br.close();
        }
    }

    public static boolean compareCSV(String object_host) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\filename_2.txt"));
        try {
            StringBuilder sb = new StringBuilder();
            String line = br.readLine();

            while (line != null) {
                sb.append(line);
                sb.append(System.lineSeparator());
                line = br.readLine();
                if (line != null) {
                    String[] object_details = line.split(",");
                    if (object_details[0].equals(object_host)) {
                        return true;
                    }
                }
            }
            String everything = sb.toString();
        } finally {
            br.close();
        }
        return false;
    }
}