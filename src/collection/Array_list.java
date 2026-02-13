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

        // Get method is use for getting the element from the list
        System.out.println(list.get(2));

        // it is use for the removing the element from the desire index
        System.out.println(list.remove(0));

        // it is denoted the class of the list
        System.out.println(list.getClass());

        // This method returns the boolean value, it checks the given element is present or not in list
        System.out.println(list.contains(54));
        System.out.println(list.contains(99));


        // Iterating the array list using the for loop
         for (int i = 0; i<list.size(); i++ ){
             System.out.println(list.get(i));
         }

         // Iterating the list using the for each loop
         for (int x : list ){
             System.out.println(x);
         }
    }
}
