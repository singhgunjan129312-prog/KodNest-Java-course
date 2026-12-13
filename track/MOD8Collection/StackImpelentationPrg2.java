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
