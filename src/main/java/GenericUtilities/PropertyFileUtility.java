package GenericUtilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyFileUtility {
	
	public String fetchDataFromPropertyFile(String key) throws IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/VTigerCommonData.properties");
		Properties p=new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;
	}
	
	public void writeBackDataToPropertyFile(String key, String Value) throws IOException {
		FileInputStream fis=new FileInputStream("./src/test/resources/VTigerCommonData.properties");
		Properties p=new Properties();
		p.load(fis);
		p.put(key, Value);
		FileOutputStream fos=new FileOutputStream("./src/test/resources/VTigerCommonData.properties");
		p.store(fos, "Property File Updated");
	}

}
