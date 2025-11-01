package files;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ReadData{
    public static void main(String[] args) throws IOException {
    	
    	FileWriter write = new FileWriter("C:\\Users\\2440634\\Desktop\\FileReadEx.txt");
    	
    	String sample = "I am Guna";
    	write.write(sample);
    	write.close();
    	
    	
        FileReader read = new FileReader("C:\\Users\\2440634\\Desktop\\process.txt");
        
        int value;
        while ((value = read.read()) != -1) {
            System.out.print((char) value); 
        }
        read.close();
    }
}
