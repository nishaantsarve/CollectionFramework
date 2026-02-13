package collection;

import java.util.ArrayList;
public class Array_list{
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(0,1);
        list.add(1,3);
        list.add(2,54);
        list.add(3,78);
        list.add(4,74);

        System.out.println(list.get(2));
    }
}
