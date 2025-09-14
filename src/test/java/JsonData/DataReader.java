package JsonData;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader 
{
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		//Below step will read Json data to string with the help of one java utility i.e. FileUtils.
		String jsonContent = FileUtils.readFileToString(new File(filePath),StandardCharsets.UTF_8); //Here we are reading file in first arg and in second arg to write file in second arg we are using that encoding format
	  
	//String to HashMap - We need to add JacksonBind dependency in our project so it can convert String file into HashMap.
		
		ObjectMapper mapper = new ObjectMapper();
		
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){
		});
		return data;
				
	
	}

}
