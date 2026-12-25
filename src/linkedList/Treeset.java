package linkedList;
import java.util.*;
public class Treeset {
public static void main(String[] args) {
	TreeSet<Integer> marks = new TreeSet<>();
    marks.add(10);
	marks.add(20);
	marks.add(40);
	marks.add(50);
	System.out.println(marks);
	System.out.println(marks.first());
	System.out.println(marks.last());
	System.out.println(marks.higher(40));
	System.out.println(marks.lower(89));
	System.out.println(marks);
	
}
}
