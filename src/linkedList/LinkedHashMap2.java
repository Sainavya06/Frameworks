package linkedList;
import java.util.LinkedHashMap;
public class LinkedHashMap2 {
public static void main(String[] args) {
	LinkedHashMap<Integer,String> students = new LinkedHashMap<>();
	students.put(101,"sai");
	students.put(102,"sri");
	students.put(103,"vii");
	students.put(104,"jk");
	Object[] keys = students.keySet().toArray();
	for(int i=0;i<keys.length;i++) {
		Integer key=(Integer)keys[i];
		String value = students.get(key);
		System.out.println("Id "+key +" Name "+value);
	}
	
	
}
}
