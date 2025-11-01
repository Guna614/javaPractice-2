package files;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class FileStreamEx {

    public static void main(String[] args) {
        try {
            FileInputStream input = new FileInputStream("C:\\Users\\2440634\\Pictures\\Screenshots\\Screenshot 2025-08-13 104921.png");
            FileOutputStream output = new FileOutputStream("C:\\Users\\2440634\\Pictures\\Screenshots\\recreated.png");

            int byteNum;
            while ((byteNum = input.read()) != -1) {
                output.write(byteNum);
            }

            input.close();
            output.close();

            System.out.println("Image recreated successfully as 'recreated.png'");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
