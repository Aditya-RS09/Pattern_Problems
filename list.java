import java.util.*;

public class list {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        // add element into the list
        list.add(10);
        list.add(30);

        list.add(1, 1000);

        System.out.println(list.get(1));
        list.set(1, 500);
        list.remove(1);
        System.out.println(list);

        int r = list.size();
        System.out.println(r);

    }
}
