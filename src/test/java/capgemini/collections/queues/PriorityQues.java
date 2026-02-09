package capgemini.collections.queues;

import capgemini.entities.Employee;
import capgemini.java8.streams.Constants;
import org.apache.logging.log4j.util.PropertySource;

import java.util.*;

/*
    What is Heap?
    A heap is a tree-based data structure that forms a complete binary tree,
    and satisfies the heap property. If A is a parent node of B, then A is ordered with
    respect to the node B for all nodes A and B in a heap. It means that the value of the
    parent node could be more than or equal to the value of the child node, or the value of
    the parent node could be less than or equal to the value of the child node.
 */

/*
The following are the applications of the priority queue:
    It is used in the Dijkstra's shortest path algorithm.
    It is used in prim's algorithm
    It is used in data compression techniques like Huffman code.
    It is used in heap sort.
    It is also used in operating system like priority scheduling, load balancing and interrupt handling.
 */

public class PriorityQues {

    /*
        It internally uses the comparable by default
        poll(): This function will remove the highest priority element from the priority queue.
        add(2): This function will insert '2' element in a priority queue.
        The priority queue can be implemented in four ways that include arrays, linked list,
                     heap data structure and binary search tree.
     */

    public static void main(String[] args) {
        /*
             Queue processes elements in insertion order.
             PriorityQueue processes based on comparator-defined priority.
         */
        // Creating a priority queue by passing comparator

        List<Employee> empList = Constants.empList;

        /**
         * Add → O(1)
         * Remove → O(1)
         */
        Queue<Employee> queue = new LinkedList<>();
        queue.add(empList.get(1));
        queue.add(empList.get(0));
        queue.add(empList.get(2));

        System.out.println("Queue response: " + Objects.requireNonNull(queue.poll()).getEmpId());


        Comparator<Employee> comparator = (e1, e2) -> Integer.compare(e2.getEmpId() , e1.getEmpId());

        /**
         * Add → O(log n)
         * Remove top → O(log n)
         * Peek → O(1)
         */
        Queue<Employee> priorityQueue = new PriorityQueue<>( comparator );
        priorityQueue.add(empList.get(1));
        priorityQueue.add(empList.get(0));
        priorityQueue.add(empList.get(2));

        System.out.println("Priority queue: " + Objects.requireNonNull(priorityQueue.poll()).getEmpId());
    }
}
