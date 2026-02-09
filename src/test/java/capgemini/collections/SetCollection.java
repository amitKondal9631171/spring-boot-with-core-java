package capgemini.collections;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetCollection {

    /**

      How does it decide “same or different”?

          Two-step verification. Airport security level.

         * Step 1 → hashCode()
             It calculates a number from the object.
            This number decides which bucket (location) to look in.
             If hash codes are different → objects are definitely different → insert.
            If hash codes are same → could be same, could be coincidence → go to step 2.

         * Step 2 → equals()
             Now it compares actual content.
             If equals() returns true → duplicate → reject.
             If false → new element → insert in same bucket.

     * @param args
     */
    public static void main(String[] args) {

        //Does not maintain insertion order or sorting
        System.out.println("=======Hash Set does not maintain order==========");
        Set<Integer> input = new HashSet<>();
        input.add(445);
        input.add(59);
        input.add(29);
        input.add(3);
        System.out.println(input);

        System.out.println("=======Tree Set maintains natural order==========");
        input = new TreeSet<>();
        input.add(445);
        input.add(59);
        input.add(29);
        input.add(3);

        System.out.println(input);

        System.out.println("=======Linked Hash Set maintains insertion order==========");
        input = new LinkedHashSet<>();
        input.add(445);
        input.add(59);
        input.add(29);
        input.add(3);

        System.out.println(input);

    }
}
