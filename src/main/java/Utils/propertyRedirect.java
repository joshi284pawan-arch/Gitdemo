package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class propertyRedirect {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		FileInputStream input = new FileInputStream("C:\\Users\\Admin\\eclipse-workspace\\Wipro\\src\\main\\java\\Utils\\config.properties");
		Properties file = new Properties ();
		file.load(input);
		//file.getProperty("url");
		System.out.println(file.getProperty("url"));
	}

}
