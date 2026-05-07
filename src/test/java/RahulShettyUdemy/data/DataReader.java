package RahulShettyUdemy.data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	public void getJasonDataToMap() throws IOException 
	{
		//read Json To string
		String path= System.getProperty("user.dir")+"\\src\\test\\java\\RahulShettyUdemy\\data\\PurchaseOrder.json";
		String jsonContent=FileUtils.readFileToString(new File(path),StandardCharsets.UTF_8);
		// String to HashMap -> Jackson Databind 
		ObjectMapper mapper= new ObjectMapper();
		List<HashMap<String, Object>> data=mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, Object>>>() {
		});
	}

}
