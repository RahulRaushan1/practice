package String;

import java.util.HashMap;
import java.util.Map;

public class A27_MostRepeatedWord {
	public static void main(String[] args) {
		String   str = "ram is  a good boy because ram is intelligent ram";
		
		String mostRepeat="";
		int noOfRepeat=0;
		
		HashMap<String,Integer> map = new HashMap<>();
		
		String [] arr  = str.split(" ");
		for(String a : arr) {
			map.put(a,map.getOrDefault(a,0)+1);
		}
		
		for(Map.Entry<String,Integer> m :map.entrySet()) {
			if(m.getValue()>noOfRepeat){
				noOfRepeat=m.getValue();
				mostRepeat = m.getKey();
			};
		}
		System.out.println("Most repeated Word is : "+ mostRepeat);
		
	}
}
