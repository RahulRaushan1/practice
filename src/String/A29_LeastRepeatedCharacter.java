package String;

public class A29_LeastRepeatedCharacter {
   public static void main(String[] args) {
	   String str = "aaabbbcddeeef";
	   int count=1;
	   int leastCount=str.length();
	   
	   for(int i=1;i<str.length();i++) {
		   if(str.charAt(i)==str.charAt(i-1)) {
			   count++;
		   }
		   else {
			   if(count<leastCount) {
				   leastCount=count;
			   }
			   count=1;
		   }
	   }
	   if(count<leastCount) {
		   leastCount=count;   
       }
	   
	   System.out.println(leastCount);
   }   
}
