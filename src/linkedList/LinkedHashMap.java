package linkedList;
import java.util.*;
public class LinkedHashMap {
	public static void main(String[] args) {
	HashMap <Integer,String> s=new HashMap<>();
	s.put(78,"sai");
	s.put(89,"sri");
	s.put(90,"sweety");
	s.put(99,"bittu");
System.out.println(s);
System.out.println(s.containsKey(101));
System.out.println(s.containsValue("arjun"));
System.out.println(s.size());
System.out.println(s.remove(78,"sai"));
System.out.println(s.remove(89,"sri"));
//System.out.println(s.remove(99,"sweety"));
System.out.println(s.replace(90,"Arjun"));
System.out.println(s.getOrDefault(90,"Arjun"));
System.out.println(s);
}
}