package capgemini.collections.list.arraylist;

import java.util.*;

public class Operations {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("X", "Y", "Z");


        //List iterator is to traverse the list in backward and forward direction
        Iterator<String> it = list.iterator();

           /* while(it.hasNext()) {

               // it.remove(); // list created is fixed size so, no structure change. Hence illegal exception here
                System.out.println(list.size());
            }*/


        list =new ArrayList<>(list);
        it = list.iterator();
        while(it.hasNext()) {

             it.remove(); // list created is fixed size so, no structure change. Hence illegal exception here
            System.out.println(list.size());
        }
    }
}
