package collections;

import java.util.HashMap;
import java.util.Map;

public class MapExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Map<String,String> map=new HashMap<>();
		map.put("101","Sailaja");
		map.put("102","Hemanthini");
		map.put("101","Meghana");
		
		for(Map.Entry<String,String> data:map.entrySet()) {
			System.out.println("keys"+data.getKey()+"values "+data.getValue());
		

	}
	}
}


