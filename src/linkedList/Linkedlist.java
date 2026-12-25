
package linkedList;
import java.util.*;
public class Linkedlist {
    public static void main(String[] args) {
        LinkedList<String> play = new LinkedList<>();
        play.add("song1");
        play.add("song2");
        play.add("song3");
        play.add("song4");
        System.out.println(play);
        play.addFirst("song8");
        play.addLast("song9");
        play.removeFirst();
        System.out.println(play);
        System.out.println(play.removeLast());
        System.out.println(play.getFirst());
        System.out.println(play.getLast());
    }
}
