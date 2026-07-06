package DDT;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class DDTJsonParser {

	public static void main(String[] args) throws Exception {

		FileReader fr = new FileReader("./src/test/resources/CommanData.json");
		
		JSONParser parser = new JSONParser();
		
		Object obj = parser.parse(fr);
		
		JSONObject map = (JSONObject) obj;
		
		System.out.println(map.get("Browser"));
		System.out.println(map.get("Url"));
		System.out.println(map.get("username"));
		System.out.println(map.get("password"));
		
		
		
	}

}
