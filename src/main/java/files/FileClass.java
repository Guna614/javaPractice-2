package files;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
public class FileClass {

	public static void main(String[] args) throws IOException {

		File file = new File("C:\\Users\\2440634\\Pictures\\Screenshots\\QE27\\sample.png");
		System.out.println(file.getAbsolutePath());
		FileUtils.writeStringToFile(file, "QEA27", "UTF-8");
		
		
		
		//		File file = new File("C:\\Users\\2440634\\Pictures\\Screenshots\\QE27");//to make a directory
		
		
		
		
		
		
		
//		System.out.println(file.getPath());
		
//		System.out.println(file.getParent());
//		file.createNewFile();
//		file1.mkdir();
//		file.exists();// returns boolean
//		file.delete();
	}

}
