package Random;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class Unique {
  public void analyzeWord(String word) {
    Set<Character> set = new LinkedHashSet<>();

    Map<Character, Integer> map = new HashMap<>();

    word = word.toLowerCase();
    for(char ch : word.toCharArray()) {
       if(ch == ' ') {
        continue;
      }
      map.put(ch, map.getOrDefault(ch, 0) + 1);
      set.add(ch);
    }

    System.out.println("Unique Characters :: "+ set);

    boolean found = false;
    for(char ch : word.toCharArray()) {
      // if(ch == ' ') {
      //   continue;
      // }
      if(map.get(ch) == 1) {
        System.out.println("First non repeating character :: " + ch);
        found = true;
        break;        
      }     
    }
    if(!found) {
      System.out.println("No non repeating character found");
    }
    
  }

  public static void main(String[] args) {
    Unique aw = new Unique();

    aw.analyzeWord("Su sa nta");

  }
}
