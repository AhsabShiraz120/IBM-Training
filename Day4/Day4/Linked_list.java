import java.util.LinkedList;

public class Linked_list {
    public static void main(String[] args) {
        LinkedList<String> list = new LinkedList<>();

        list.add("one");
        list.add("Two");
        list.add("Three");
        System.out.println(list);

        System.out.println(list.get(0));
        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        list.remove();// removes 
        list.set(1, "Java");//update
        System.out.println(list);
        System.out.println(list.contains("Java"));
        System.out.println(list.size());
        list.remove(1);
        System.out.println(list);
    }
}
