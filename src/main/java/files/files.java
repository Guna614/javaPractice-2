package files;

import java.io.FileReader;
import java.io.IOException;

public class files{
    public static void main(String[] args) throws IOException {
        FileReader read = new FileReader("C:\\Users\\2440634\\Desktop\\process.txt");
        int value;

        while ((value = read.read()) != -1) {
            System.out.print((char) value); // Use print instead of println for better formatting
        }

        read.close();
    }
}
