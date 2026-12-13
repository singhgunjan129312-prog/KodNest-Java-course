import java.util.ArrayDeque;

public class ArrayDeqDemo2 {

	public static void main(String[] args) {

		ArrayDeque ad = new ArrayDeque();

		ad.add(10);

		ad.add(20);

		ad.add(30);

		ad.add(40);

		ad.add(50);

		System.out.println(ad);

		System.out.println(ad.poll());

		System.out.println(ad);

		System.out.println(ad.peek());

		System.out.println(ad);

		System.out.println(ad.peekFirst());

		System.out.println(ad);

		System.out.println(ad.peekLast());

		ad.add(30);

		System.out.println(ad);

		ad.offer(999);

		System.out.println(ad);

		ad.add(888);

		System.out.println(ad);

	}



}

profile photo
Sharanabasava
12:22 PM
import java.util.*;

public class StackImplDemo {

	public static void main(String[] args) {

		ArrayDeque ad = new ArrayDeque();

		ad.push(10);

		ad.push(20);

		ad.push(30);

		ad.push(40);

		ad.push(50);

		System.out.println(ad); 

		System.out.println(ad.pop());

		System.out.println(ad.pop());

		System.out.println(ad.pop());

		System.out.println(ad.pop());

		System.out.println(ad.pop());

		//System.out.println(ad.remove());//NoSuchElementException

		System.out.println(ad.poll());

		System.out.println(ad.pop());

	}

}

New
profile photo
Sharanabasava
12:25 PM
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;


class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        int n = sc.nextInt();


        Queue<String> tickets = new ArrayDeque<String>();


        for (int i = 0; i < n; i++) {
            String id = sc.next();
            tickets.offer(id);
        }


        while (!tickets.isEmpty()) {
            System.out.println(tickets.poll());
        }


        sc.close();
    }
}
profile photo
Sharanabasava
12:37 PM
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;


class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        String urgent = sc.next();
        String regular1 = sc.next();
        String regular2 = sc.next();


        Deque<String> tasks = new ArrayDeque<String>();


        tasks.offerLast(regular1);
        tasks.offerLast(regular2);


        tasks.offerFirst(urgent);


        while (!tasks.isEmpty()) {
            System.out.println(tasks.pollFirst());
        }


        sc.close();
    }
}
