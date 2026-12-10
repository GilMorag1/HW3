package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;


public class CollectionsExercise {

    /*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
     */
    public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
        Set<Character> keys = new HashSet<>();
        HashMap<Character, Integer> keys_counts_max = new HashMap<>();
        for (Map<Character, Set<String>> m : mapsList) {
            keys.addAll(m.keySet());
        }

        for (Character c : keys) {
            HashMap<String, Integer> seen_counts = new HashMap<>();
            for (Map<Character, Set<String>> m : mapsList) {
                if (m.get(c) != null) {
                    Set<String> currStrings = m.get(c);
                    for (String s : currStrings) {
                        if (seen_counts.containsKey(s)) {
                            int j = seen_counts.get(s);
                            seen_counts.put(s, j + 1);
                        } else {
                            seen_counts.put(s, 1);
                        }
                    }
                }
            }
            int best = 0;
            for (int v : seen_counts.values()) {
                best = Math.max(best, v);
            }
            keys_counts_max.put(c, best);
        }
        return keys_counts_max;
    }

    /*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
     */
    public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
       	class listComparator implements Comparator<Integer>{
			@Override
			public int compare(Integer i1,Integer i2){
				double sub = Math.cos(i1%p)-Math.cos(i2%p);
				if(sub > 0){return 1;}
				else if(sub<0){return -1;}
				else {return 0;}

			}
		}
		List<Integer> answer = new ArrayList<>(lst);
		Collections.sort(answer, new listComparator());
        return answer;
    }
}
