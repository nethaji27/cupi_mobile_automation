package Utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {

	
	private static Properties p= new Properties();
	
	static {
		try(InputStream input=ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
			if(input ==null) {
				System.out.println("unable to find config.properties");
			}
			else {
				p.load(input);
			}
		} catch(IOException e) {
			e.printStackTrace();
		}
	}
	
	public static String get(String key) {
		return p.getProperty(key);
	}
}
