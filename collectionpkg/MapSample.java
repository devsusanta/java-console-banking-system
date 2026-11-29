package collectionpkg;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class MapSample {
  public static void main(String[] args) {
    TreeMap<String, String> myMap = new TreeMap<>();

    
    myMap.put("IN", "India");
    myMap.put("US", "United States");
    myMap.put("UK", "United Kingdom");
    myMap.put("CN", "China");

    // System.out.println(myMap.get("UK"));

    for(Map.Entry<String, String> map: myMap.entrySet()) {
      System.out.println(map.getKey() + ":" + map.getValue());
    }
  }
}
