package files;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class BufferReaderClass {

    public static void main(String[] args) throws IOException {
        FileReader fReader = new FileReader("C:\\Users\\2440634\\Desktop\\quizs.txt");
        BufferedReader reader = new BufferedReader(fReader);
        FileWriter fWrite = new FileWriter("C:\\Users\\2440634\\Desktop\\quizs_copy2.txt");
        BufferedWriter writer = new BufferedWriter(fWrite); // Fixed: passed fWrite instead of null

        String fileData;
        while ((fileData = reader.readLine()) != null) {
            writer.write(fileData);
            writer.newLine();
            System.out.println(fileData);
        }

        reader.close();
        writer.close();
    }
}
